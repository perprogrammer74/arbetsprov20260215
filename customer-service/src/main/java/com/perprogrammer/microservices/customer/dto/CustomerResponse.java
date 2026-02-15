package com.perprogrammer.microservices.customer.dto;
public record CustomerResponse(String id, String name, String address,
                               String email, String telephone) { }
