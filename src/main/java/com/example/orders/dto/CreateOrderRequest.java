package com.example.orders.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record CreateOrderRequest(
        @NotBlank String orderId,
        @NotBlank String userId,
        @NotNull BigDecimal amount,
        @NotBlank String currency
) {}
