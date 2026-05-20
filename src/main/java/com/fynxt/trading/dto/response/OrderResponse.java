package com.fynxt.trading.dto.response;

import com.fynxt.trading.entity.enums.OrderSide;
import com.fynxt.trading.entity.enums.OrderStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class OrderResponse {

    private Long id;

    private String traderId;

    private String stock;

    private String sector;

    private Integer quantity;

    private OrderSide side;

    private OrderStatus status;

    private LocalDateTime createdAt;
}