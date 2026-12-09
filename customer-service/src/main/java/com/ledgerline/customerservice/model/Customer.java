package com.ledgerline.customerservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "customers",
        uniqueConstraints = {
                @UniqueConstraint(name = "uniq_customers_email", columnNames = "email"),
                @UniqueConstraint(name = "uniq_customers_external_id", columnNames = "external_id"),

        })
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Version
    private Integer version;    // optimistic concurrency
    @Column(name = "first_name", nullable = false)
    private String firstName;
    @Column(name = "last_name", nullable = false)
    private String lastName;
    @Column(name = "email", nullable = false)
    private String email;
    @Column(name = "address", nullable = false)
    private String address;
    @Column(name = "external_id", nullable = false, unique = true)
    private String externalId; // treat as idempotency key for Create
    @Enumerated(EnumType.STRING)
    @Column(name = "kycStatus", nullable = false)
    private KycStatus kycStatus;
    @Column(name = "active", nullable = false)
    private Boolean active;
    @Column(name = "request_fingerprint", nullable = false)
    private String requestFingerprint;
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
