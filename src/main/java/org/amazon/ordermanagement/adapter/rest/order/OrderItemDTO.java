package org.amazon.ordermanagement.adapter.rest.order;

import lombok.Builder;
import org.amazon.ordermanagement.domain.OrderItem;

@Builder(toBuilder = true)
public record OrderItemDTO(Long id, String productName, Integer quantity, Double price) {
  public OrderItem toModel() {
    return OrderItem.builder()
        .id(this.id)
        .productName(this.productName)
        .quantity(this.quantity)
        .price(this.price)
        .build();
  }

  public static OrderItemDTO toDataObject(OrderItem orderItem) {
    return OrderItemDTO.builder()
        .id(orderItem.id())
        .productName(orderItem.productName())
        .quantity(orderItem.quantity())
        .price(orderItem.price())
        .build();
  }
}
