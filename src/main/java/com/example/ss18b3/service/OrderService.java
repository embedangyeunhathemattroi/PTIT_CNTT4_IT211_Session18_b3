package com.example.ss18b3.service;
import com.example.ss18b3.dto.OrderRequest;
import com.example.ss18b3.entity.Order;

import java.util.List;

public interface OrderService {

    Order createOrder(OrderRequest request,String username);

    List<Order> myOrders(String username);

    List<Order> getAllOrders();

    Order updateStatus(Long id,String status);
}