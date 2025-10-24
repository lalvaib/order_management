package org.amazon.ordermanagement.adapter.persistence.order;

import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.OrderStatus;
import org.amazon.ordermanagement.service.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;
import java.util.List;

class CustomerRepositoryImplTest {
  private final CustomerDatabaseRepository customerDatabaseRepository =
      Mockito.mock(CustomerDatabaseRepository.class);

  private final OrderDatabaseRepository orderDatabaseRepository =
      Mockito.mock(OrderDatabaseRepository.class);

  private final OrderItemDatabaseRepository orderItemDatabaseRepository =
      Mockito.mock(OrderItemDatabaseRepository.class);

  private CustomerRepository customerRepository = null;

  private Customer customer =
      new Customer(123L, "Jane Doe", "test@gmail.com", "Street", "39943948");

  @BeforeEach
  void setUp() {
    customerRepository =
        new CustomerRepositoryImpl(
            customerDatabaseRepository, orderDatabaseRepository, orderItemDatabaseRepository);
  }

  @Test
  void shouldCreateCustomer() {
    customerRepository.createCustomer(customer);
    CustomerDTO customerDTO =
        new CustomerDTO(
            customer.id(), customer.name(), customer.email(), customer.address(), customer.phone());
    Mockito.verify(customerDatabaseRepository, Mockito.times(1)).createCustomer(customerDTO);
  }

  @Test
  void shouldlistAllOrdersForACustomer() {
    OrderDTO orderDTO=new OrderDTO(1L,customer.id(), OrderStatus.PENDING , LocalDateTime.now(),null);
    Mockito.when(orderDatabaseRepository.listAll(customer.id())).thenReturn(List.of(orderDTO));
    OrderItemDTO orderItemDTO = new OrderItemDTO(23L, 1L, "Washing Machine", 2, 19.99);
    Mockito.when(orderItemDatabaseRepository.getByOrderId(1L)).thenReturn(List.of(orderItemDTO));
    customerRepository.listAllOrders(customer);
    Mockito.verify(orderDatabaseRepository, Mockito.times(1)).listAll(customer.id());
    Mockito.verify(orderItemDatabaseRepository, Mockito.times(1)).getByOrderId(1L);
  }
}
