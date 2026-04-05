package com.nelson.customerapi.service;

import java.util.List;
import com.nelson.customerapi.model.Customer;
import com.nelson.customerapi.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repository;
     
    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Customer> getCustomers() {
        return repository.findAll();
    }
}
