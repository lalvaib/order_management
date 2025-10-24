package org.amazon.ordermanagement.domain;

import lombok.Builder;
import org.amazon.ordermanagement.adapter.persistence.order.OrderItemDTO;

@Builder(toBuilder = true)
public record OrderItem(Long id, String productName, Integer quantity, Double price) {}
