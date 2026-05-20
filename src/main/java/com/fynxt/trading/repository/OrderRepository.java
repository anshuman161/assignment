package com.fynxt.trading.repository;

import com.fynxt.trading.entity.Order;
import com.fynxt.trading.entity.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {

    long countByTraderIdAndStatus(String traderId, OrderStatus status);
}