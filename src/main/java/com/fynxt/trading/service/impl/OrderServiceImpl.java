package com.fynxt.trading.service.impl;

import com.fynxt.trading.dto.request.PlaceOrderRequest;
import com.fynxt.trading.entity.Order;
import com.fynxt.trading.entity.Portfolio;
import com.fynxt.trading.entity.enums.OrderStatus;
import com.fynxt.trading.exception.BusinessException;
import com.fynxt.trading.repository.OrderRepository;
import com.fynxt.trading.repository.PortfolioRepository;
import com.fynxt.trading.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final PortfolioRepository portfolioRepository;

    @Override
    @Transactional
    public Order placeOrder(PlaceOrderRequest request) {

        long pendingOrders =
                orderRepository.countByTraderIdAndStatus(
                        request.getTraderId(),
                        OrderStatus.PENDING
                );

        if (pendingOrders >= 3) {
            throw new BusinessException(
                    "Trader cannot have more than 3 pending orders"
            );
        }

        if (request.getSide().name().equals("SELL")) {

            Portfolio portfolio =
                    portfolioRepository.findByTraderIdAndStock(
                                    request.getTraderId(),
                                    request.getStock())
                            .orElseThrow(() ->
                                    new BusinessException("Stock not found"));

            if (portfolio.getQuantity() < request.getQuantity()) {
                throw new BusinessException(
                        "Insufficient shares for SELL order"
                );
            }
        }

        Order order = Order.builder()
                .traderId(request.getTraderId())
                .stock(request.getStock())
                .sector(request.getSector())
                .quantity(request.getQuantity())
                .side(request.getSide())
                .status(OrderStatus.PENDING)
                .build();

        return orderRepository.save(order);
    }

    @Override
    @Transactional
    public Order fillOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new BusinessException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BusinessException(
                    "Only PENDING orders can be filled"
            );
        }

        Portfolio portfolio =
                portfolioRepository.findByTraderIdAndStock(
                                order.getTraderId(),
                                order.getStock())
                        .orElse(
                                Portfolio.builder()
                                        .traderId(order.getTraderId())
                                        .stock(order.getStock())
                                        .sector(order.getSector())
                                        .quantity(0)
                                        .build()
                        );

        if (order.getSide().name().equals("BUY")) {
            portfolio.setQuantity(
                    portfolio.getQuantity() + order.getQuantity()
            );
        } else {
            portfolio.setQuantity(
                    portfolio.getQuantity() - order.getQuantity()
            );
        }

        portfolioRepository.save(portfolio);

        order.setStatus(OrderStatus.FILLED);

        return orderRepository.save(order);
    }

    @Override
    @Transactional
    public Order cancelOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new BusinessException("Order not found"));

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BusinessException(
                    "Only PENDING orders can be cancelled"
            );
        }

        order.setStatus(OrderStatus.CANCELLED);

        return orderRepository.save(order);
    }
}