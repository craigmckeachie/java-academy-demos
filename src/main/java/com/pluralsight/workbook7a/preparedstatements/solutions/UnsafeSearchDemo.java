package com.pluralsight.workbook7a.preparedstatements.solutions;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UnsafeSearchDemo {

    public static void main(String[] args) {
        // Workbook 7a pp. 120 and 127. Don't write code like this: it's here to show the danger.
        BasicDataSource dataSource = new BasicDataSource();
        // the database name at the end of the URL works like USE sakila;
        dataSource.setUrl("jdbc:mysql://localhost:3306/sakila");
        dataSource.setUsername("root");
        dataSource.setPassword(System.getenv("DB_PASSWORD"));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Last name to search for: ");
        String lastName = scanner.nextLine();

        // the user's text is glued into the SQL
        String sql = "SELECT first_name, last_name FROM customer WHERE last_name = '" + lastName + "'";
        System.out.println("Running: " + sql);

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            int count = 0;
            while (resultSet.next()) {
                System.out.println(resultSet.getString("first_name") + " " + resultSet.getString("last_name"));
                count = count + 1;
            }
            System.out.println(count + " customer(s) found");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
