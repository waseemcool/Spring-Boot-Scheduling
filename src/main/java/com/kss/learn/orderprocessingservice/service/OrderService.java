package com.kss.learn.orderprocessingservice.service;

import com.kss.learn.orderprocessingservice.dto.OrderRequest;
import com.kss.learn.orderprocessingservice.entity.Order;
import com.kss.learn.orderprocessingservice.repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    public Order createOrder(OrderRequest orderRequest) {
        Order order = new Order();
        order.setCustomerEmail(orderRequest.getCustomerEmail());
        return orderRepo.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

}