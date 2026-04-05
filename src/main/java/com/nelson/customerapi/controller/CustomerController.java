package com.nelson.customerapi.controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nelson.customerapi.model.Customer;
import com.nelson.customerapi.service.CustomerService;
@RestController
@RequestMapping("/customers")
public class CustomerController {
private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }
    @GetMapping
    public List<Customer> getAll() {
        return service.getCustomers();
    }
}
