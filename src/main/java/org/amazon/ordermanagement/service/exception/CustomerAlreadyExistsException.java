package org.amazon.ordermanagement.service.exception;

public class CustomerAlreadyExistsException extends RuntimeException {
  public CustomerAlreadyExistsException(String s) {
    super(s);
  }
}
