package com.hiresh.ticketrush.event;

import com.hiresh.ticketrush.event.enums.EventStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private String venue;
    private Instant startsAt;
    private BigDecimal price;
    @Enumerated(EnumType.STRING)
    private EventStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}
