package org.example.laptopstore.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.laptopstore.dto.request.order.OrderProductRequest;
import org.example.laptopstore.dto.request.order.OrderRequest;
import org.example.laptopstore.dto.response.order.OrderResponse;
import org.example.laptopstore.entity.InfoUserReceive;
import org.example.laptopstore.entity.Order;
import org.example.laptopstore.entity.OrderItem;
import org.example.laptopstore.entity.ProductVariant;
import org.example.laptopstore.repository.OrderItemsRepository;
import org.example.laptopstore.repository.OrderRepository;
import org.example.laptopstore.service.DiscountService;
import org.example.laptopstore.service.InfoUserReceiveService;
import org.example.laptopstore.service.OrderSerivce;
import org.example.laptopstore.service.ProductVariantSerivce;
import org.example.laptopstore.service.UserAccountService;
import org.example.laptopstore.service.WardService;
import org.example.laptopstore.util.enums.OrderStatus;
import org.example.laptopstore.util.enums.PaymentStatus;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderSerivce {
    private final ProductVariantSerivce productVariantSerivce;
    private final UserAccountService userAccountService;
    private final WardService wardService;
    private final InfoUserReceiveService infoUserReceiveService;
    private final OrderRepository orderRepository;
    private final OrderItemsRepository orderItemsRepository;
    private final ModelMapper modelMapper;
    private final DiscountService discountService;
    @Override
    public OrderResponse insertOrder(OrderRequest orderRequest) {
        // Khởi tạo và lưu thông tin người nhận hàng
        InfoUserReceive infoUserReceive = new InfoUserReceive();
        infoUserReceive.setFullName(orderRequest.getFullName());
        infoUserReceive.setWard(wardService.getWardById(orderRequest.getWardId()));
        infoUserReceive.setEmail(orderRequest.getEmail());
        infoUserReceive.setPhoneNumber(orderRequest.getPhoneNumber());
        infoUserReceive.setDetailAddress(orderRequest.getDetailAddress());
        InfoUserReceive savedInfo = infoUserReceiveService.save(infoUserReceive);

        // Tạo đơn hàng
        Order order = new Order();
        order.setUser(userAccountService.getUserById(orderRequest.getUserId()));
        order.setInfoUserReceive(savedInfo);
        order.setPaymentStatus(PaymentStatus.UNPAID);
        order.setPaymentMethod(orderRequest.getPaymentMethod());
        order.setNote(orderRequest.getNote());
        order.setStatus(OrderStatus.PENDING);
        discountService.miniusDiscount(orderRequest.getDiscountId());
        Order savedOrder = orderRepository.save(order);

        // Lưu các sản phẩm trong đơn hàng
        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderProductRequest productRequest : orderRequest.getOrderProductRequestList()) {
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setDiscount(orderRequest.getDiscount());
            orderItem.setPriceAtOrderTime(productRequest.getPriceAtOrderTime());
            orderItem.setQuantity(productRequest.getQuantity());
            orderItem.setProductCode(productRequest.getProductCode());
            orderItem.setProductVariant(productVariantSerivce.getProductVariant(productRequest.getProductVariantId()));
            orderItem.setProductName(productRequest.getProductName());
            orderItem.setProductColor(productRequest.getProductColor());
            orderItem.setProductImage(productRequest.getProductImage());
            orderItems.add(orderItem);
        }
        orderItemsRepository.saveAll(orderItems);

        // Trả về phản hồi đã ánh xạ
        return new OrderResponse(savedOrder.getId());
    }

    @Override
    public Order findById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }

    @Override
    public BigDecimal totalOrder(Long orderId) {
        return null;
    }

    @Override
    public Order saved(Order order) {
        return orderRepository.save(order);
    }


}
