package org.amazon.ordermanagement.adapter.persistence.order;

import java.util.ArrayList;
import java.util.List;
import org.amazon.ordermanagement.service.exception.CustomerAlreadyExistsException;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerDatabaseRepository {
  public static List<CustomerDTO> customerDTOS =
      new ArrayList<>() {
        {
          add(
              new CustomerDTO(
                  1L,
                  "John Doe",
                  "john.doe@email.com",
                  "123 Main St, City, Country",
                  "+1-555-0123"));
          add(
              new CustomerDTO(
                  2L,
                  "Jane Smith",
                  "jane.smith@email.com",
                  "456 Oak Ave, Town, Country",
                  "+1-555-0124"));
        }
      };

  public CustomerDTO createCustomer(CustomerDTO customerDTO) {
    if (existsByEmail(customerDTO.email())) {
      throw new CustomerAlreadyExistsException(
          "Customer with email " + customerDTO.email() + " already exists.");
    }
    customerDTOS.add(customerDTO);
    return customerDTO;
  }

  public boolean existsByEmail(String email) {
    return customerDTOS.stream().anyMatch(c -> c.email().equals(email));
  }
}
