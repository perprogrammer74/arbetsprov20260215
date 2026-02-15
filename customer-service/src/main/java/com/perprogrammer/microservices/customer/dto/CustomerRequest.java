package com.perprogrammer.microservices.customer.dto;

import lombok.Builder;

@Builder
public record CustomerRequest(String id, String name, String address,
                               String email, String telephone) {
}
