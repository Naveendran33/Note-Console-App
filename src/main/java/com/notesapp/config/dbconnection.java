package com.notesapp.config;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class dbconnection {
    private static String url;
    private static String username;
    private static String password;

    static {
        Properties props = new Properties();
        try (InputStream input = dbconnection.class.getClassLoader().getResourceAsStream("app.properties")) {
            if (input == null) {
                throw new RuntimeException("Unable to find app.properties");
            }
            props.load(input);

            // Fetch from environment variables if present, fallback to properties file
            url = getEnvOrDefault("DB_URL", props.getProperty("db.url"));
            username = getEnvOrDefault("DB_USERNAME", props.getProperty("db.username"));
            password = getEnvOrDefault("DB_PASSWORD", props.getProperty("db.password"));

            validateConfig();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String getEnvOrDefault(String envKey, String defaultValue) {
        String envValue = System.getenv(envKey);
        return envValue != null ? envValue : defaultValue;
    }

    private static void validateConfig() {
        if (url == null || username == null || password == null) {
            throw new RuntimeException("Database configuration properties are missing in app.properties or environment variables");
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
