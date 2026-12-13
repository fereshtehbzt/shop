package com.shop;

import java.security.SecureRandom;

public class Order {
    private final int id;
    private String productName;
    private Customer customer;

    public Order( String productName, Customer customer) {
        this.id = new SecureRandom().nextInt();
        this.productName = productName;
        this.customer = customer;
    }

    public int getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}
