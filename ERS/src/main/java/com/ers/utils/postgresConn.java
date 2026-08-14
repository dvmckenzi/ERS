package com.ers.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class postgresConn {
    private static postgresConn con;
    // Read connection parameters from environment variables
    private final String url;
    private final String username;
    private final String password;

    // Private constructor prevents instantiation from outside
    private postgresConn() {
        this.url = System.getenv("ERS_DB_URL");
        this.username = System.getenv("ERS_DB_USER");
        this.password = System.getenv("ERS_DB_PASS");
        // Fail-fast validation: Verify environment setup
        if (this.url == null || this.username == null || this.password == null) {
            throw new IllegalStateException(
                    "Critical Error: Database environment variables (ERD_DB_URL, ERD_DB_USER, ERD_DB_PASS) are not configured."
            );
        }
    }

    // Factory method returning a connection
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
    // Global access point for the Singleton instance
    public static synchronized postgresConn getInstance() {
        if (con == null) {
            con = new postgresConn();
        }
        return con;
    }
}
