package com.shop;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderService {
    private Connection connection;

    public OrderService(Connection connection) {
        this.connection = connection;
    }

    public void showAllOrders() throws SQLException {
        try (Connection connection = DatabaseConnector.getConnection()) {
            String sql = "select * from orders inner join customer on customer.id = orders.customer_id";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                System.out.println("ORDER ID:" + resultSet.getString("id") + ", " + resultSet.getString("product_name") + ", " +
                        resultSet.getString("date") + ", " + "CUSTOMER ID: " + resultSet.getString("customer_id") + ", " +
                        resultSet.getString("name") + ", " + resultSet.getString("phone"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void showOrdersByCustomerId(int customerId) throws SQLException {
        String searchedProduct = "select * from orders inner join customer on customer.id = orders.customer_id where customer.id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(searchedProduct);
        preparedStatement.setInt(1, customerId);
        ResultSet resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            do {
                System.out.println("ORDER ID:" + resultSet.getString("id") + ", " + resultSet.getString("product_name") + ", "
                        + resultSet.getString("date") + ", " + "CUSTOMER ID: " + resultSet.getString("customer_id") + ", " +
                        resultSet.getString("name") + ", " + resultSet.getString("phone"));
            } while (resultSet.next());
        } else {
            System.out.println("not found");
        }
    }
}
