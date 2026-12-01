package com.syeed.eservices.registration;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository repository;
    private final IdempotencyRepository idempotencyRepository;

    public CustomerService(CustomerRepository repository, IdempotencyRepository idempotencyRepository) {
        this.repository = repository;
        this.idempotencyRepository = idempotencyRepository;
    }

    @Transactional   // customer + key are saved together, or neither is saved
    public CustomerResponse create(CreateCustomerRequest req, String idemKey) {

        // 1. Seen this key before? → return the SAME result, create nothing
        if (idemKey != null) {
            Optional<IdempotencyRecord> existing = idempotencyRepository.findById(idemKey);
            if (existing.isPresent()) {
                Customer c = repository.findById(existing.get().getCustomerId()).orElseThrow();
                return toResponse(c);
            }
        }

        // 2. Layer 2: friendly duplicate check
        if (repository.existsByCivilId(req.civilId())) {
            throw new DuplicateCustomerException(req.civilId());
        }

        try {
            Customer saved = repository.saveAndFlush(
                    new Customer(req.fullName(), req.civilId(), req.email(), req.mobile()));

            // 3. Remember the key → this customer
            if (idemKey != null) {
                idempotencyRepository.save(new IdempotencyRecord(idemKey, saved.getId()));
            }
            return toResponse(saved);

        } catch (DataIntegrityViolationException e) {
            // Layer 3: DB blocked a duplicate at the same moment
            throw new DuplicateCustomerException(req.civilId());
        }
    }

    private CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(c.getId(), c.getFullName(), c.getCreatedAt());
    }
}