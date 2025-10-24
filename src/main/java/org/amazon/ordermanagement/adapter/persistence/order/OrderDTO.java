package org.amazon.ordermanagement.adapter.persistence.order;

import lombok.Builder;
import org.amazon.ordermanagement.adapter.rest.order.OrderItemDTO;
import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.Order;
import org.amazon.ordermanagement.domain.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

@Builder(toBuilder = true)
public record OrderDTO(
        Long id,
        Long customerId,
        OrderStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
  public static OrderDTO toDataObject(Order order) {
    return new OrderDTO(
        order.id(), order.customerId(), order.status(), order.createdAt(), order.updatedAt());
  }

  public Order toOrder() {
    return Order.builder()
            .customerId(customerId)
        .id(this.id)
        .status(this.status)
        .createdAt(this.createdAt)
        .updatedAt(this.updatedAt)
        .build();
  }
}
