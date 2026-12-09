package com.pluralsight.workbook7a.jdbc;

public class EnvironmentVariablesDemo {

    public static void main(String[] args) {
        // Workbook 7a p. 115 types the password into the code; ours reads it from an environment variable
        // The value is set in IntelliJ's run configuration, never in the code
        String password = System.getenv("DB_PASSWORD");

        // TODO: print whether DB_PASSWORD is set, and how many characters it has (never the password itself)
    }
}
