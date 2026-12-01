package com.syeed.eservices.registration;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {   // constructor injection
        this.repository = repository;
    }

    public CustomerResponse create(CreateCustomerRequest req) {
        // Layer 2: friendly check
        if (repository.existsByCivilId(req.civilId())) {
            throw new DuplicateCustomerException(req.civilId());
        }

        try {
            Customer saved = repository.saveAndFlush(
                    new Customer(req.fullName(), req.civilId(), req.email(), req.mobile()));
            return new CustomerResponse(saved.getId(), saved.getFullName(), saved.getCreatedAt());

        } catch (DataIntegrityViolationException e) {
            // Layer 3: two requests at the same moment → the DB blocked the second one
            throw new DuplicateCustomerException(req.civilId());
        }
    }
}