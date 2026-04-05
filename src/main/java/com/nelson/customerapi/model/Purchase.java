package com.nelson.customerapi.model;

import java.util.List;

public class Purchase {
private List<Product> products;   
    public Purchase(List<Product> products) {
        this.products = products;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

}
