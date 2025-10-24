package org.amazon.ordermanagement.adapter.persistence.order;

import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.Order;
import org.amazon.ordermanagement.domain.OrderItem;
import org.amazon.ordermanagement.service.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.random.RandomGenerator;

@Component
public class CustomerRepositoryImpl implements CustomerRepository {

  private final CustomerDatabaseRepository customerDatabaseRepository;

  private final OrderDatabaseRepository orderDatabaseRepository;

  private final OrderItemDatabaseRepository orderItemDatabaseRepository;

  @Autowired
  public CustomerRepositoryImpl(
      CustomerDatabaseRepository customerDatabaseRepository,
      OrderDatabaseRepository orderDatabaseRepository,
      OrderItemDatabaseRepository orderItemDatabaseRepository) {
    this.customerDatabaseRepository = customerDatabaseRepository;
    this.orderDatabaseRepository = orderDatabaseRepository;
    this.orderItemDatabaseRepository = orderItemDatabaseRepository;
  }

  @Override
  public Customer createCustomer(Customer customer) {
    customerDatabaseRepository.createCustomer(CustomerDTO.toDataObject(customer));
    return customer;
  }

  @Override
  public List<Order> listAllOrders(Customer customer) {
    return orderDatabaseRepository.listAll(customer.id()).stream()
        .map(
            order -> {
              List<OrderItem> orderItems =
                  orderItemDatabaseRepository.getByOrderId(order.id()).stream()
                      .map(OrderItemDTO::toOrderItem)
                      .toList();
              return order.toOrder().toBuilder().items(orderItems).build();
            })
        .toList();
  }
}
