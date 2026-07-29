package com.payflow.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

/**
 * Database Connection Utility for PayFlow application.
 * Manages JDBC connections for MySQL 8 via JNDI DataSource with fallback to DriverManager.
 */
public class DBConnection {

    private static final Logger LOGGER = Logger.getLogger(DBConnection.class.getName());
    private static DataSource dataSource;
    private static boolean jndiLookupFailed = false;

    static {
        initDataSource();
    }

    private DBConnection() {
        // Prevent instantiation
    }

    /**
     * Initializes JNDI DataSource if context is available.
     */
    private static void initDataSource() {
        try {
            Context initContext = new InitialContext();
            Context envContext = (Context) initContext.lookup("java:/comp/env");
            dataSource = (DataSource) envContext.lookup("jdbc/PayFlowDB");
            LOGGER.info("JNDI DataSource 'jdbc/PayFlowDB' initialized successfully.");
        } catch (NamingException e) {
            jndiLookupFailed = true;
            LOGGER.log(Level.INFO, "JNDI DataSource lookup 'jdbc/PayFlowDB' not found. Falling back to direct DriverManager connection.");
        }
    }

    /**
     * Obtains a active JDBC Connection to MySQL 8 database.
     *
     * @return Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        if (dataSource != null && !jndiLookupFailed) {
            return dataSource.getConnection();
        }

        // Direct DriverManager fallback loading driver from AppConfig
        String driver = AppConfig.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");
        String url = AppConfig.getProperty("db.url");
        String username = AppConfig.getProperty("db.username");
        String password = AppConfig.getProperty("db.password");

        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "MySQL JDBC Driver not found: " + driver, e);
            throw new SQLException("Database driver missing: " + driver, e);
        }

        return DriverManager.getConnection(url, username, password);
    }

    /**
     * Safely closes a Connection.
     *
     * @param conn Connection to close
     */
    public static void close(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Failed to close database connection", e);
            }
        }
    }

    /**
     * Safely closes a Statement / PreparedStatement.
     *
     * @param stmt Statement to close
     */
    public static void close(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Failed to close statement", e);
            }
        }
    }

    /**
     * Safely closes a ResultSet.
     *
     * @param rs ResultSet to close
     */
    public static void close(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "Failed to close result set", e);
            }
        }
    }

    /**
     * Safely closes Connection, Statement, and ResultSet objects.
     *
     * @param conn Connection object
     * @param stmt Statement object
     * @param rs   ResultSet object
     */
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        close(rs);
        close(stmt);
        close(conn);
    }
}
