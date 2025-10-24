package org.amazon.ordermanagement.service;

import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.random.RandomGenerator;

@Component
public class CustomerService {
  private final CustomerRepository customerRepository;

  @Autowired
  public CustomerService(CustomerRepository customerRepository) {
    this.customerRepository = customerRepository;
  }

  public Customer create(Customer customer) {
    Customer customerWithId =
        customer.toBuilder().id(RandomGenerator.getDefault().nextLong()).build();

    return customerRepository.createCustomer(customerWithId);
  }

  public List<Order> getAllOrders(Customer customer) {
    return customerRepository.listAllOrders(customer);
  }
}
