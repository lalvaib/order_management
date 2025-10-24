package org.amazon.ordermanagement.service;

import org.amazon.ordermanagement.domain.Order;
import org.amazon.ordermanagement.domain.OrderItem;
import org.amazon.ordermanagement.domain.OrderStatus;
import org.amazon.ordermanagement.service.exception.OperationNotSupportedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.random.RandomGenerator;

@Component
public class OrderService {

  private final OrderRepository orderRepository;

  @Autowired
  public OrderService(OrderRepository orderRepository) {
    this.orderRepository = orderRepository;
  }

  public Order create(Order order) {
    List<OrderItem> orderItems =
        order.items().stream()
            .map(
                orderItem ->
                    orderItem.toBuilder().id(RandomGenerator.getDefault().nextLong()).build())
            .toList();
    Order updatedOrder =
        order.toBuilder().id(RandomGenerator.getDefault().nextLong()).status(OrderStatus.PENDING)
                .createdAt(LocalDateTime.now()).items(orderItems).build();
    return orderRepository.create(updatedOrder);
  }

  public Order update(Order order) {
    return orderRepository.update(order);
  }

  public Order get(Order order) {
    return orderRepository.get(order);
  }

  public Order cancel(Order order) {
      Order existingOrder = orderRepository.get(order);
      if(order.status() == OrderStatus.PENDING) {
        Order updatedOrder = existingOrder.toBuilder()
                .status(OrderStatus.CANCELLED)
                .updatedAt(LocalDateTime.now())
                .build();
        orderRepository.update(updatedOrder);
      }
      else{
          throw new OperationNotSupportedException("Only PENDING orders can be cancelled");
      }

      return orderRepository.get(order);
  }
}
