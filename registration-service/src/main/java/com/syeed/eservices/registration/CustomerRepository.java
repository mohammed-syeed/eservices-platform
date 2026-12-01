package com.syeed.eservices.registration;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    boolean existsByCivilId(String civilId);   // ← Layer 2: the friendly check
}