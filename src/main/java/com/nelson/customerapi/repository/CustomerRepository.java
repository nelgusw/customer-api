package com.nelson.customerapi.repository;

import java.util.List;

import com.nelson.customerapi.model.Customer;

public interface CustomerRepository {
   List<Customer> findAll();
   
}
