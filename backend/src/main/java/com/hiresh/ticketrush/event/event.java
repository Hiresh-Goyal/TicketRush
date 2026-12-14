package com.hiresh.ticketrush.event;

import com.hiresh.ticketrush.event.enums.EventStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.math.BigDecimal;
import java.time.Instant;

public class event {
    private Long id;
    private String name;
    private String description;
    private String venue;
    private Instant startsAt;
    private BigDecimal price;
    private EventStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}
