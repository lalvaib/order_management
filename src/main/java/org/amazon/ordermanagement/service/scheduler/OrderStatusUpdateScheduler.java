package org.amazon.ordermanagement.service.scheduler;

import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.OrderStatus;
import org.amazon.ordermanagement.service.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class OrderStatusUpdateScheduler {

    private final OrderRepository orderRepository;

    @Autowired
    public OrderStatusUpdateScheduler(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Scheduled(fixedRate = 5000)
    public void processOrders() {
        orderRepository.getAllOrders(OrderStatus.PENDING).stream().forEach(
            order -> {
                // Simulate order processing
                System.out.println("Processing order ID: " + order.id() + " at " + LocalDateTime.now());
                // Update order status to PROCESSING
                orderRepository.update(order.toBuilder().status(OrderStatus.PROCESSING).updatedAt(LocalDateTime.now()).build());
            }
        );
    }

}

