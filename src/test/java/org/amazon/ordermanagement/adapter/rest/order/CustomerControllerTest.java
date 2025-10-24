package org.amazon.ordermanagement.adapter.rest.order;

import org.amazon.ordermanagement.OrderManagementApplication;
import org.amazon.ordermanagement.domain.Customer;
import org.amazon.ordermanagement.domain.OrderStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    classes = OrderManagementApplication.class)
class CustomerControllerTest {

  @Autowired private TestRestTemplate restTemplate;

  private static <T> HttpEntity<T> toHttpEntity(T body) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    return new HttpEntity<>(body, headers);
  }

  @Test
  void shouldCreateCustomer() {
    CustomerDTO dto =
        new CustomerDTO(null, "John Doe", "test@gmail.com", "123 Main St", "555-1234");
    HttpEntity<CustomerDTO> entity = toHttpEntity(dto);

    ResponseEntity<CustomerDTO> response =
        restTemplate.postForEntity("/customer", entity, CustomerDTO.class);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
  }


  @Test
  void shouldCreateAndListAllOrders() {
    OrderDTO orderDTO = new OrderDTO(null, List.of(new OrderItemDTO(null, "Product A", 2, 10.0)), OrderStatus.PENDING,null,null);
    HttpEntity<OrderDTO> entity = toHttpEntity(orderDTO);
    ResponseEntity<OrderDTO> response =
            restTemplate.postForEntity("/customer/1/orders", entity, OrderDTO.class);

    assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    ResponseEntity<OrderDTO[]> listResponse =
            restTemplate.getForEntity("/customer/1/orders", OrderDTO[].class);
    assertThat(listResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
    assertThat(listResponse.getBody()).isNotEmpty();

  }
}
