package org.amazon.ordermanagement.adapter.persistence.order;

import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.Order;
import org.amazon.ordermanagement.domain.OrderItem;
import org.amazon.ordermanagement.domain.OrderStatus;
import org.amazon.ordermanagement.service.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderRepositoryImpl implements OrderRepository {

  private final OrderDatabaseRepository orderDatabaseRepository;

  private final OrderItemDatabaseRepository orderItemDatabaseRepository;

  @Autowired
  public OrderRepositoryImpl(
      OrderDatabaseRepository orderDatabaseRepository,
      OrderItemDatabaseRepository orderItemDatabaseRepository) {
    this.orderDatabaseRepository = orderDatabaseRepository;
    this.orderItemDatabaseRepository = orderItemDatabaseRepository;
  }

  @Override
  public Order create( Order order) {
    OrderDTO orderDTO = OrderDTO.toDataObject(order);
    orderDatabaseRepository.save(orderDTO);
    order.items().stream()
        .map(item -> OrderItemDTO.toDataObject(item, order))
        .forEach(orderItemDatabaseRepository::save);
    return order;
  }

  @Override
  public Order get(Order order) {
    Order existingOrder = orderDatabaseRepository.getByOrderId(order.id()).get().toOrder();
    List<OrderItem> items =
        orderItemDatabaseRepository.getByOrderId(order.id()).stream()
            .map(OrderItemDTO::toOrderItem)
            .toList();
    existingOrder = existingOrder.toBuilder().items(items).build();
    return existingOrder;
  }

  @Override
  public Order update(Order order) {
    orderDatabaseRepository.update(OrderDTO.toDataObject(order)).toOrder();
    return get(order);
  }

  @Override
  public List<Order> getAllOrders(OrderStatus orderStatus) {
    return orderDatabaseRepository.getAll(orderStatus).stream()
        .map(orderDTO -> {
          Order existingOrder = orderDTO.toOrder();
          List<OrderItem> items =
              orderItemDatabaseRepository.getByOrderId(orderDTO.id()).stream()
                  .map(OrderItemDTO::toOrderItem)
                  .toList();
          existingOrder = existingOrder.toBuilder().items(items).build();
          return existingOrder;
        })
        .toList();
  }
}
