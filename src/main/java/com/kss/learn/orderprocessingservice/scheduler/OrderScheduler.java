package com.kss.learn.orderprocessingservice.scheduler;

import com.kss.learn.orderprocessingservice.entity.Order;
import com.kss.learn.orderprocessingservice.repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderScheduler {

    @Autowired
    OrderRepo orderRepo;

    @Scheduled(fixedRate = 5000)
    //@Scheduled(fixedDelay = 5000)
    //@Scheduled(initialDelay = 7000, fixedDelay = 5000)
    //@Scheduled(cron = "* * * * * *")
    public void processPendingOrders() {
        System.out.println("Processing Pending Orders...");
        List<Order> orders = orderRepo.findByStatus("PENDING");
        orders.forEach(order -> {
            order.setStatus("COMPLETED");
            System.out.println(order.getCustomerEmail());
            orderRepo.save(order);
        });
        System.out.println("Processed Pending Orders : " + orders.size());
    }

}