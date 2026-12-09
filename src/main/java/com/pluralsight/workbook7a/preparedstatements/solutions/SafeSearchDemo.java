package com.pluralsight.workbook7a.preparedstatements.solutions;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SafeSearchDemo {

    public static void main(String[] args) {
        // Workbook 7a pp. 120-123 and 129
        BasicDataSource dataSource = new BasicDataSource();
        // the database name at the end of the URL works like USE sakila;
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername("root");
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Last name to search for: ");
        String lastName = scanner.nextLine();

        // a ? where the user's text goes: it can only ever be a value, never SQL
        String sql = "SELECT first_name, last_name FROM customer WHERE last_name = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, lastName);

            try (ResultSet resultSet = statement.executeQuery()) {
                int count = 0;
                while (resultSet.next()) {
                    System.out.println(resultSet.getString("first_name") + " " + resultSet.getString("last_name"));
                    count = count + 1;
                }
                System.out.println(count + " customer(s) found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
