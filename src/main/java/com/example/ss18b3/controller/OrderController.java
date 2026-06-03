package com.example.ss18b3.controller;


import com.example.ss18b3.dto.OrderRequest;
import com.example.ss18b3.entity.Order;
import com.example.ss18b3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order createOrder(
            @RequestBody OrderRequest request,
            Authentication authentication
    ) {

        return orderService.createOrder(
                request,
                authentication.getName()
        );
    }

    @GetMapping("/my")
    public List<Order> myOrders(Authentication authentication) {

        return orderService.myOrders(authentication.getName());
    }

    @GetMapping
    public List<Order> getAllOrders() {

        return orderService.getAllOrders();
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {

        return orderService.updateStatus(id,status);
    }
}