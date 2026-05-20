package com.fynxt.trading.service;

import com.fynxt.trading.dto.request.PlaceOrderRequest;
import com.fynxt.trading.entity.Order;

public interface OrderService {

    Order placeOrder(PlaceOrderRequest request);

    Order fillOrder(Long orderId);

    Order cancelOrder(Long orderId);
}