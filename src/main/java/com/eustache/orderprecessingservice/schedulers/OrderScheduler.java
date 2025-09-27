package com.eustache.orderprecessingservice.schedulers;

import com.eustache.orderprecessingservice.entity.Order;
import com.eustache.orderprecessingservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderScheduler {
    @Autowired
    OrderRepository orderRepository;

    @Scheduled(initialDelay = 10000, fixedDelay = 5000)
    public void processPendingOrders(){
        System.out.println("Processing Orders...");
        List<Order> orders = orderRepository.findByStatus("PENDING");
        orders.forEach(order -> {
            // Process each order (e.g., update status, notify user, etc.)
            order.setStatus("COMPLETED");
            System.out.println(order.getCustomerEmail() + " your order is completed.");
            orderRepository.save(order);
        });
        System.out.println("Processed {} pending orders." + orders.size());
    }
}
