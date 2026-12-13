package com.shop;

import com.sun.jndi.ldap.Connection;

public class OrderService {
    private Connection connection;

    public OrderService(Connection connection) {
        this.connection = connection;
    }
}
