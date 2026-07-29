package com.payflow.dao;

import com.payflow.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Abstract Base Data Access Object providing common database execution logic.
 * Enforces PreparedStatement usage across all database operations for SQL injection prevention.
 */
public abstract class BaseDAO {

    protected final Logger logger = Logger.getLogger(getClass().getName());

    /**
     * Retrieves a database connection from DBConnection pool/driver.
     *
     * @return Connection object
     * @throws DAOException if connection cannot be opened
     */
    protected Connection getConnection() throws DAOException {
        try {
            return DBConnection.getConnection();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error obtaining database connection", e);
            throw new DAOException("Failed to establish database connection", e);
        }
    }

    /**
     * Binds parameters to a PreparedStatement dynamically.
     *
     * @param stmt   PreparedStatement instance
     * @param params parameters to bind (1-indexed)
     * @throws SQLException if binding fails
     */
    protected void setStatementParameters(PreparedStatement stmt, Object... params) throws SQLException {
        if (params != null) {
            for (int i = 0; i < params.length; i++) {
                stmt.setObject(i + 1, params[i]);
            }
        }
    }

    /**
     * Executes an INSERT, UPDATE, or DELETE query using PreparedStatement.
     *
     * @param sql    SQL query string with ? placeholders
     * @param params query parameters
     * @return number of affected rows
     * @throws DAOException if query execution fails
     */
    protected int executeUpdate(String sql, Object... params) throws DAOException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            setStatementParameters(stmt, params);
            return stmt.executeUpdate();

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error executing update query: " + sql, e);
            throw new DAOException("Database update operation failed", e);
        }
    }

    /**
     * Executes an INSERT query and returns generated auto-increment primary key ID.
     *
     * @param sql    INSERT query string
     * @param params query parameters
     * @return generated ID or -1 if failed
     * @throws DAOException if query execution fails
     */
    protected long executeInsertAndGetGeneratedKey(String sql, Object... params) throws DAOException {
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            setStatementParameters(stmt, params);
            int affectedRows = stmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getLong(1);
                    }
                }
            }
            return -1;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error executing insert with generated key: " + sql, e);
            throw new DAOException("Database insert operation failed", e);
        }
    }

    /**
     * Rollback transaction safely.
     *
     * @param conn Connection object
     */
    protected void rollback(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                logger.log(Level.WARNING, "Error during transaction rollback", e);
            }
        }
    }

    /**
     * Closes JDBC resources safely.
     *
     * @param conn Connection
     * @param stmt Statement / PreparedStatement
     * @param rs   ResultSet
     */
    protected void closeResources(Connection conn, Statement stmt, ResultSet rs) {
        DBConnection.close(conn, stmt, rs);
    }
}
