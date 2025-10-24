package org.amazon.ordermanagement.adapter.rest.order;

import lombok.Builder;
import org.amazon.ordermanagement.domain.Order;
import org.amazon.ordermanagement.domain.OrderItem;
import org.amazon.ordermanagement.domain.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;

@Builder(toBuilder = true)
public record OrderDTO(
    Long id,
    List<OrderItemDTO> items,
    OrderStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {

  public static OrderDTO fromModel(Order order) {
    return new OrderDTO(
        order.id(),
        order.items().stream().map(OrderItemDTO::toDataObject).toList(),
        order.status(),
        order.createdAt(),
        order.updatedAt());
  }

    public Order toModel(Long customerId) {
        List<OrderItem> orderItems =
            this.items.stream().map(OrderItemDTO::toModel).toList();
        return Order.builder()
            .id(this.id)
                .customerId(customerId)
            .items(orderItems)
            .status(this.status)
            .createdAt(this.createdAt)
            .updatedAt(this.updatedAt)
            .build();
    }
}
