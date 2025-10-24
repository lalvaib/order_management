package org.amazon.ordermanagement.adapter.persistence.order;

import org.amazon.ordermanagement.domain.Order;
import org.amazon.ordermanagement.domain.OrderItem;

public record OrderItemDTO(
    Long id, Long orderId, String productName, Integer quantity, Double price) {
  public static OrderItemDTO toDataObject(OrderItem orderItem, Order order) {
    return new OrderItemDTO(
        orderItem.id(),
        order.id(),
        orderItem.productName(),
        orderItem.quantity(),
        orderItem.price());
  }
    public OrderItem toOrderItem() {
        return OrderItem.builder()
            .id(this.id)
            .productName(this.productName)
            .quantity(this.quantity)
            .price(this.price)
            .build();
    }
}
