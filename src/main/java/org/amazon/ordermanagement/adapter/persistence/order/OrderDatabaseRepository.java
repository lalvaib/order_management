package org.amazon.ordermanagement.adapter.persistence.order;

import org.amazon.ordermanagement.domain.OrderStatus;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class OrderDatabaseRepository {
  private static List<OrderDTO> orders = new ArrayList<>();

  public Optional<OrderDTO> getByOrderId(Long orderId) {
    return orders.stream().filter(orderDTO -> orderDTO.id().equals(orderId)).findFirst();
  }

  public OrderDTO save(OrderDTO orderDTO) {
    orders.add(orderDTO);
    return orderDTO;
  }

  public OrderDTO update(OrderDTO orderDTO) {
    OrderDTO existingOrder = getByOrderId(orderDTO.id()).get();
    orders.remove(existingOrder);
    return save(orderDTO);
  }

  public List<OrderDTO> listAll(Long customerId) {
    return orders.stream()
        .filter(orderDTO -> orderDTO.customerId().equals(customerId))
        .collect(Collectors.toList());
  }

  public List<OrderDTO> getAll(OrderStatus orderStatus) {
    return orderStatus!=null ? orders.stream()
        .filter(orderDTO -> orderDTO.status().equals(orderStatus))
        .collect(Collectors.toList()) : orders;
  }
}
