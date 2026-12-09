package com.pluralsight.workbook7a.preparedstatements;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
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

        // TODO: put a ? where the last name goes, instead of gluing it in
        String sql = "SELECT first_name, last_name FROM customer WHERE last_name = '" + lastName + "'";

        // TODO: use a PreparedStatement, and setString(1, lastName) before running it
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
