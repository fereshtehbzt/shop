package com.shop;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
     try (Connection connection = DatabaseConnector.getConnection()) {
         OrderService orderService = new OrderService(connection);
         orderService.showAllOrders();
         System.out.print("enter the customer id:");
         int customerId = scanner.nextInt();
         orderService.showOrdersByCustomerId(customerId);
     }catch (SQLException e){
         e.printStackTrace();
     }
    }
}
