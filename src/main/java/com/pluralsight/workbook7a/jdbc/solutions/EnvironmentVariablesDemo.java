package com.pluralsight.workbook7a.jdbc.solutions;

public class EnvironmentVariablesDemo {

    public static void main(String[] args) {
        // Workbook 7a p. 115 types the password into the code; ours reads it from an environment variable
        // The value is set in IntelliJ's run configuration, never in the code
        String password = System.getenv("DB_PASSWORD");

        // null means this program's run configuration has no DB_PASSWORD
        if (password == null) {
            System.out.println("DB_PASSWORD is not set");
        } else {
            System.out.println("DB_PASSWORD is set: " + password.length() + " characters");
        }
    }
}
