package org.amazon.ordermanagement.service;

import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.Order;

import java.util.List;

public interface CustomerRepository {
  Customer createCustomer(Customer customer);

  List<Order> listAllOrders(Customer customer);
}
