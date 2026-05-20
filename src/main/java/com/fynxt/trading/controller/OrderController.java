package com.fynxt.trading.controller;

import com.fynxt.trading.dto.request.PlaceOrderRequest;
import com.fynxt.trading.entity.Order;
import com.fynxt.trading.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> placeOrder(
            @RequestBody PlaceOrderRequest request
    ) {
        return ResponseEntity.ok(
                orderService.placeOrder(request)
        );
    }

    @PutMapping("/{id}/fill")
    public ResponseEntity<Order> fillOrder(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                orderService.fillOrder(id)
        );
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Order> cancelOrder(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                orderService.cancelOrder(id)
        );
    }
}