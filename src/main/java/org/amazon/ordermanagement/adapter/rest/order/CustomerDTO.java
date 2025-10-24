package org.amazon.ordermanagement.adapter.rest.order;

import lombok.Builder;
import org.amazon.ordermanagement.domain.Customer;

/**
 * For now it is same for both request and response, but it should be separated later. One request,
 * One Response
 *
 * @param name
 * @param email
 * @param address
 * @param phone
 */
@Builder(toBuilder = true)
public record CustomerDTO(Long id, String name, String email, String address, String phone) {

  public static CustomerDTO fromModel(Customer createdCustomer) {
    return CustomerDTO.builder()
        .id(createdCustomer.id())
        .name(createdCustomer.name())
        .email(createdCustomer.email())
        .address(createdCustomer.address())
        .phone(createdCustomer.phone())
        .build();
  }

  public Customer toModel() {
    return Customer.builder()
        .id(this.id)
        .name(this.name)
        .email(this.email)
        .address(this.address)
        .phone(this.phone)
        .build();
  }
}
