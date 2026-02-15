package com.perprogrammer.microservices.customer.service;

import com.perprogrammer.microservices.customer.dto.CustomerRequest;
import com.perprogrammer.microservices.customer.dto.CustomerResponse;
import com.perprogrammer.microservices.customer.model.Customer;
import com.perprogrammer.microservices.customer.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerResponse createCustomer(CustomerRequest customerRequest) {
        Customer customer = Customer.builder()
                .name(customerRequest.name())
                .address(customerRequest.address())
                .email(customerRequest.email())
                .telephone(customerRequest.telephone())
                .build();
        log.info("Saving customer name ; " + customer.getName());
        customerRepository.save(customer);
        log.info("Customer created successfully");
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getAddress(),
                customer.getEmail(),  customer.getTelephone()  );
    }

    public Customer updateCustomer(String Id, Customer customerRequest) {

        log.info("Saving customer name ; " + customerRequest.getName());
        // 1. Check if the customer exists first
        Customer existingCustomer = customerRepository.findById(Id).get();
        existingCustomer.setName(customerRequest.getName());
        existingCustomer.setAddress(customerRequest.getAddress());
        existingCustomer.setEmail(customerRequest.getEmail());
        existingCustomer.setTelephone(customerRequest.getTelephone());
        customerRepository.save(existingCustomer);

        return existingCustomer;
    }

    @Transactional
    public void deleteCustomer(String customerId) {
        log.info("Deleting customer with id " + customerId);
        if (customerRepository.existsById(customerId)) {
            customerRepository.deleteById(customerId);
            log.info("Customer found and deleted: " + customerId);
        } else {
            log.info("Customer NOT FOUND in DB: " + customerId);
        }

    }

    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(customer -> new CustomerResponse(customer.getId(), customer.getName(), customer.getAddress(),
                        customer.getEmail(),
                        customer.getTelephone()))
                .toList();
    }
}
