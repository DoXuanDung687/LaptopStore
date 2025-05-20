package org.example.laptopstore.service;

import org.example.laptopstore.dto.request.order.OrderRequest;
import org.example.laptopstore.dto.response.PageResponse;
import org.example.laptopstore.dto.response.order.HistoryOrder;
import org.example.laptopstore.dto.response.order.OrderResponse;
import org.example.laptopstore.entity.Order;

import org.example.laptopstore.util.enums.OrderStatus;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

public interface OrderSerivce {
    OrderResponse insertOrder(OrderRequest orderRequest);
    Order findById(Long id);
    BigDecimal totalOrder(Long orderId);
    Order saved(Order order);

    void restoreOrderToSystem();

    PageResponse<HistoryOrder> getHistoryOrders(Pageable pageable, Long userId, OrderStatus status, String sort);

    OrderResponse refund(Long orderId);
}
