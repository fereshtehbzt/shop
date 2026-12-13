package com.shop;

import java.sql.Connection;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {
     try (Connection connection = DatabaseConnector.getConnection()) {
         OrderService orderService = new OrderService(connection);
         orderService.showAllOrders();
     }catch (SQLException e){
         e.printStackTrace();
     }
    }
}
