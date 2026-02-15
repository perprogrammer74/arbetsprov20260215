package com.perprogrammer.microservices.customer.controller;

//package com.perprogrammer.microservices.customer.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.perprogrammer.microservices.customer.dto.CustomerRequest;
import com.perprogrammer.microservices.customer.dto.CustomerResponse;
import com.perprogrammer.microservices.customer.model.Customer;
import com.perprogrammer.microservices.customer.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateCustomer() throws Exception {
        // Arrange
        CustomerRequest request = new CustomerRequest("id-123", "John Doe", "123 St", "john@mail.com", "070123");
        CustomerResponse response = new CustomerResponse("id-123", "John Doe", "123 St", "john@mail.com", "070123");

        Mockito.when(customerService.createCustomer(any(CustomerRequest.class))).thenReturn(response);

        // Act & Assert
        mockMvc.perform(post("/api/customer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value("id-123"))
                .andExpect(jsonPath("$.name").value("John Doe"));
    }

    @Test
    void shouldUpdateCustomer() throws Exception {
        // Arrange
        String customerId = "id-123";
        Customer updatedCustomer = Customer.builder()
                .id(customerId)
                .name("Jane Doe")
                .address("New Ave")
                .build();

        Mockito.when(customerService.updateCustomer(eq(customerId), any(Customer.class)))
                .thenReturn(updatedCustomer);

        // Act & Assert
        mockMvc.perform(put("/api/customer/{id}", customerId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedCustomer)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Jane Doe"));
    }

    @Test
    void shouldDeleteCustomer() throws Exception {
        // Arrange
        String customerId = "id-123";

        // Act & Assert
        mockMvc.perform(delete("/api/customer/{id}", customerId))
                .andExpect(status().isAccepted());

        Mockito.verify(customerService, Mockito.times(1)).deleteCustomer(customerId);
    }
}