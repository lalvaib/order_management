package org.amazon.ordermanagement.adapter.rest.order;

import lombok.extern.slf4j.Slf4j;
import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.Order;
import org.amazon.ordermanagement.service.CustomerService;
import org.amazon.ordermanagement.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequestMapping(value = "/customer")
public class CustomerController {
  private final CustomerService customerService;

  private final OrderService orderService;

  @Autowired
  public CustomerController(CustomerService customerService, OrderService orderService) {
    this.customerService = customerService;
    this.orderService = orderService;
  }

  //TODO Customer validation should also be done
  @PostMapping("")
  public ResponseEntity<CustomerDTO> create(@RequestBody CustomerDTO customerDTO) {
    Customer createdCustomer = customerService.create(customerDTO.toModel());
    return ResponseEntity.ok(CustomerDTO.fromModel(createdCustomer));
  }

  //TODO Customer validation should also be done
  @GetMapping("{customerId}/orders")
  public ResponseEntity<List<OrderDTO>> getAllOrders(@PathVariable Long customerId) {
    Customer customer = Customer.builder().id(customerId).build();
    List<Order> orders = customerService.getAllOrders(customer);
    return ResponseEntity.ok(orders.stream().map(OrderDTO::fromModel).toList());
  }

  //TODO Customer validation should also be done
  @PostMapping("{customerId}/orders")
  public ResponseEntity<OrderDTO> getOrder(
      @PathVariable Long customerId, @RequestBody OrderDTO orderDTO) {
    Order order = orderService.create(orderDTO.toModel(customerId));
    return ResponseEntity.ok(OrderDTO.fromModel(order));
  }

  //TODO Customer validation should also be done
  @GetMapping("{customerId}/orders/{orderId}")
  public ResponseEntity<OrderDTO> getOrder(
      @PathVariable Long customerId, @PathVariable Long orderId) {
    Customer customer = Customer.builder().id(customerId).build();
    Order existingOrder =
        customerService.getAllOrders(customer).stream()
            .filter(order1 -> order1.id().equals(orderId))
            .findFirst()
            .orElse(null);
    return ResponseEntity.ok(OrderDTO.fromModel(existingOrder));
  }

  //TODO Customer validation should also be done
  @PostMapping("{customerId}/orders/{orderId}/cancel")
  public ResponseEntity<OrderDTO> cancelOrder(
      @PathVariable Long customerId, @PathVariable Long orderId) {
    Order order = Order.builder().id(orderId).build();
    Order cancelledOrder = orderService.cancel(order);
    return ResponseEntity.ok(OrderDTO.fromModel(cancelledOrder));
  }
}
