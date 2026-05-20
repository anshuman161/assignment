package com.fynxt.trading.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FillOrderRequest {

    @NotNull(message = "Order ID is required")
    private Long orderId;
}