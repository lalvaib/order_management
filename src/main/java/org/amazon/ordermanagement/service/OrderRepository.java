package org.amazon.ordermanagement.service;

import org.amazon.ordermanagement.adapter.persistence.order.OrderDTO;
import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.Order;
import org.amazon.ordermanagement.domain.OrderStatus;

import java.util.List;

public interface OrderRepository {
  Order create(Order order);

  Order get(Order order);

  Order update(Order order);

  List<Order> getAllOrders(OrderStatus orderStatus);

}
