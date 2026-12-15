package com.hiresh.ticketrush.booking.entity;

import com.hiresh.ticketrush.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(
        name = "idempotency_record",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "userId_idempotencyKey_unique", // Optional, but recommended for clear error logs
                        columnNames = {"user_id", "idempotency_key"}
                )
        }
)
public class IdempotencyRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;
    @Column(name = "idempotency_key")
    String idempotencyKey;
    String requestHash;
    Instant createdAt;
}
