package org.amazon.ordermanagement.adapter.persistence.order;

import org.amazon.ordermanagement.domain.Customer;

public record CustomerDTO(Long id, String name, String email, String address, String phone) {
  public static CustomerDTO toDataObject(Customer customerDTO) {
    return new CustomerDTO(
        customerDTO.id(), customerDTO.name(), customerDTO.email(), customerDTO.address(), customerDTO.phone());
  }
}
