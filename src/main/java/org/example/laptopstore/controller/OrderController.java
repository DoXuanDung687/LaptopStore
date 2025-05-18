package org.example.laptopstore.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.laptopstore.dto.request.order.OrderRequest;
import org.example.laptopstore.dto.response.ApiResponse;
import org.example.laptopstore.dto.response.order.OrderResponse;
import org.example.laptopstore.service.OrderSerivce;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import static org.example.laptopstore.util.Constant.SUCCESS;
import static org.example.laptopstore.util.Constant.SUCCESS_MESSAGE;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/order")
public class OrderController {
    private final OrderSerivce orderSerivce;
    @PostMapping
    public ApiResponse<Object> insertOrder(@RequestBody OrderRequest orderRequest) {
        OrderResponse response = orderSerivce.insertOrder(orderRequest);
        return ApiResponse.builder()
                .message(SUCCESS_MESSAGE)
                .code(SUCCESS)
                .data(response)
                .build();
    }
}
