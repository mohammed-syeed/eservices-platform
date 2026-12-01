package com.syeed.eservices.registration;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "customers",
        uniqueConstraints = @UniqueConstraint(columnNames = "civil_id"))   // ← Layer 3: the real guard!
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "civil_id", nullable = false)
    private String civilId;

    @Column(nullable = false)
    private String email;

    private String mobile;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt = Instant.now();

    protected Customer() {}   // JPA needs an empty constructor

    public Customer(String fullName, String civilId, String email, String mobile) {
        this.fullName = fullName;
        this.civilId = civilId;
        this.email = email;
        this.mobile = mobile;
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getCivilId() { return civilId; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
    public Instant getCreatedAt() { return createdAt; }
}