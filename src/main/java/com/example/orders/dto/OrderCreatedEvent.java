package com.example.orders.dto;

import java.math.BigDecimal;

public record OrderCreatedEvent(
        String orderId,
        String userId,
        BigDecimal amount,
        String currency,
        long occurredAtEpochMs,
        String traceId
) {}
