package com.example.ss18b3.service.impl;


import com.example.ss18b3.dto.OrderRequest;
import com.example.ss18b3.entity.*;
import com.example.ss18b3.repository.*;
import com.example.ss18b3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public Order createOrder(OrderRequest request, String username) {

        User user = userRepository.findByUsername(username).orElseThrow();

        Product product = productRepository.findById(request.getProductId()).orElseThrow();

        Order order = new Order();

        order.setUser(user);
        order.setCreatedDate(LocalDateTime.now());
        order.setStatus("PENDING");

        double total = product.getPrice() * request.getQuantity();

        order.setTotalMoney(total);

        OrderItem item = new OrderItem();

        item.setProduct(product);
        item.setQuantity(request.getQuantity());
        item.setPriceBuy(product.getPrice());
        item.setOrder(order);

        order.setOrderItems(List.of(item));

        return orderRepository.save(order);
    }

    @Override
    public List<Order> myOrders(String username) {

        User user = userRepository.findByUsername(username).orElseThrow();

        return orderRepository.findByUser(user);
    }

    @Override
    public List<Order> getAllOrders() {

        return orderRepository.findAll();
    }

    @Override
    public Order updateStatus(Long id, String status) {

        Order order = orderRepository.findById(id).orElseThrow();

        order.setStatus(status);

        return orderRepository.save(order);
    }
}