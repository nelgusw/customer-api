package com.nelson.customerapi.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nelson.customerapi.model.Customer;
import com.nelson.customerapi.model.Product;
import com.nelson.customerapi.model.Purchase;

@Repository
public class CustomerRepositoryImpl implements  CustomerRepository {

    @Override
    public List<Customer> findAll() {
        Product p1 = new Product("Laptop", 1000);
        Product p2 = new Product("Mouse", 50);
        Product p3 = new Product("Keyboard", 80);

        Product p4 = new Product("Phone", 800);
        Product p5 = new Product("Charger", 30);
        Product p6 = new Product("Headphones", 120);
        Product p7 = new Product("Monitor", 300);

        Purchase purchase1 = new Purchase(List.of(p1, p2, p3));
        Purchase purchase2 = new Purchase(List.of(p4, p5, p6, p7));

        Customer c1 = new Customer("John", List.of(purchase1, purchase2));
        Customer c2 = new Customer("Maria", List.of(purchase1, purchase2));

        return List.of(c1, c2);
    }

}
