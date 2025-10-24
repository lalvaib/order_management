package org.amazon.ordermanagement.adapter.persistence.order;

import org.amazon.ordermanagement.domain.OrderItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class OrderItemDatabaseRepository {
  List<OrderItemDTO> orderItems = new ArrayList<>();

  public List<OrderItemDTO> saveAll(List<OrderItemDTO> orderItemDTO) {
    orderItems.addAll(orderItemDTO);
    return orderItemDTO;
  }

  public OrderItemDTO save(OrderItemDTO orderItemDTO) {
    orderItems.add(orderItemDTO);
    return orderItemDTO;
  }

  public List<OrderItemDTO> getByOrderId(Long orderId) {
    return orderItems.stream()
        .filter(orderItemDTO -> orderItemDTO.orderId().equals(orderId))
        .collect(Collectors.toList());
  }
}
