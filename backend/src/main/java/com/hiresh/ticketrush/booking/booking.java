package com.hiresh.ticketrush.booking;

import com.hiresh.ticketrush.booking.enums.BookingStatus;

import java.math.BigDecimal;
import java.time.Instant;

public class booking {
    private Long id;
    private Long userId;
    private Long eventId;
    private Integer quantity;
    private BigDecimal price;
    private BookingStatus status;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant expiresAt;
}
