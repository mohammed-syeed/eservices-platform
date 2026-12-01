package com.syeed.eservices.registration;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)          // ← 201
    public CustomerResponse create(@Valid @RequestBody CreateCustomerRequest req) {   // ← @Valid = Layer 1
        return service.create(req);
    }
}