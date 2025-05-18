package org.example.laptopstore.repository;

import org.example.laptopstore.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface OrderItemsRepository extends JpaRepository<OrderItem, Long> {
    @Query("SELECT SUM((oi.priceAtOrderTime * oi.quantity) - oi.quantity) FROM OrderItem oi WHERE oi.order.id = :orderId")
    BigDecimal countTotal(@Param("orderId") Long orderId);

}
