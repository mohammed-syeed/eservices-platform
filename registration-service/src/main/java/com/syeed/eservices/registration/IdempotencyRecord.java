package com.syeed.eservices.registration;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "idempotency_keys")
public class IdempotencyRecord {

    @Id
    @Column(name = "idem_key", length = 100)
    private String key;                 // the key itself is the primary key → can't be saved twice

    @Column(name = "customer_id", nullable = false)
    private Long customerId;            // which customer this key created

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    protected IdempotencyRecord() {}

    public IdempotencyRecord(String key, Long customerId) {
        this.key = key;
        this.customerId = customerId;
    }

    public Long getCustomerId() { return customerId; }
}