package org.example.laptopstore.service;

import org.example.laptopstore.dto.request.order.OrderRequest;
import org.example.laptopstore.dto.response.order.OrderResponse;
import org.example.laptopstore.entity.Order;

import java.math.BigDecimal;

public interface OrderSerivce {
    OrderResponse insertOrder(OrderRequest orderRequest);
    Order findById(Long id);
    BigDecimal totalOrder(Long orderId);
    Order saved(Order order);
}
