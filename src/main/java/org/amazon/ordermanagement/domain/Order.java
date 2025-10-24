package org.amazon.ordermanagement.domain;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder(toBuilder = true)
public record Order(
    Long id,
    Long customerId,
    List<OrderItem> items,
    OrderStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {

}
