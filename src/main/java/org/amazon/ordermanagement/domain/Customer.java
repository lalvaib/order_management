package org.amazon.ordermanagement.domain;

import java.util.List;
import lombok.Builder;

@Builder(toBuilder = true)
public record Customer(
    Long id, String name, String email, String address, String phone) {}
