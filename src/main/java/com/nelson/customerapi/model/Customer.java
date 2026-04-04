package com.nelson.customerapi.model;

import java.util.List;

public class Customer {
 private String name;
 private List<Purchase> purchases;

    public Customer(String name, List<Purchase> purchases) {
        this.name = name;
        this.purchases = purchases;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Purchase> getPurchases() {
        return purchases;
    }

    public void setPurchases(List<Purchase> purchases) {
        this.purchases = purchases;
    }
}