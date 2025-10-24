package org.amazon.ordermanagement.adapter.persistence.order;

import org.amazon.ordermanagement.service.exception.CustomerAlreadyExistsException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class CustomerDatabaseRepositoryTest {

  CustomerDatabaseRepository customerRepository = new CustomerDatabaseRepository();

  @Test
  void shouldNotCreateCustomerIfExists() {
    // given
    CustomerDTO existingCustomer =
        new CustomerDTO(
            1L, "John Doe", "john.doe@email.com", "123 Main St, City, Country", "+1-555-0123");
    assertThrows(
        CustomerAlreadyExistsException.class,
        () -> customerRepository.createCustomer(existingCustomer));
  }

  @Test
  void shouldCreateCustomerIfNotExists() {
    CustomerDTO newCustomer =
        new CustomerDTO(
            4L, "John Doe", "john.doel@email.com", "123 Main St, City, Country", "+1-555-0123");
    customerRepository.createCustomer(newCustomer);
    assertThat(customerRepository.existsByEmail("john.doel@email.com")).isTrue();
  }

  @Test
  void shouldReturnTrueIfexistsByEmail() {
    assertThat(customerRepository.existsByEmail("john.doe@email.com")).isTrue();
  }

  @Test
  void shouldReturnFalseIfNotExistsByEmail() {
    assertThat(customerRepository.existsByEmail("dummy@email.com")).isFalse();
  }
}
