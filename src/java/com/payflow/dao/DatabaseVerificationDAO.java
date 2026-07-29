package com.payflow.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/**
 * Diagnostic DAO to verify database connection health, schema tables, and PreparedStatement execution.
 */
public class DatabaseVerificationDAO extends BaseDAO {

    /**
     * Tests basic connectivity to payflow_db by executing a ping statement.
     *
     * @return true if connection is active and responsive
     */
    public boolean testConnection() {
        String sql = "SELECT 1";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            return rs.next() && rs.getInt(1) == 1;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Database connection verification failed", e);
            return false;
        }
    }

    /**
     * Verifies existence and record counts across all 5 PayFlow tables.
     *
     * @return Map of table names to record count or -1 if table is missing/inaccessible
     */
    public Map<String, Long> getTableRecordCounts() {
        Map<String, Long> tableCounts = new HashMap<>();
        String[] tables = {"users", "wallets", "transactions", "fraud_alerts", "notifications"};

        for (String table : tables) {
            // Note: Table name is checked against strict internal whitelist before query construction
            String sql = "SELECT COUNT(*) FROM " + table;
            try (Connection conn = getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    tableCounts.put(table, rs.getLong(1));
                }
            } catch (Exception e) {
                logger.log(Level.WARNING, "Failed to query count for table: " + table, e);
                tableCounts.put(table, -1L);
            }
        }

        return tableCounts;
    }

    /**
     * Verifies that the seeded System Administrator account exists in database.
     *
     * @return true if Admin account exists
     */
    public boolean verifyAdminAccountExists() {
        String sql = "SELECT COUNT(*) FROM users WHERE role = ? AND email = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "ADMIN");
            stmt.setString(2, "admin@payflow.com");

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1) > 0;
                }
            }
        } catch (SQLException | DAOException e) {
            logger.log(Level.SEVERE, "Error verifying admin account existence", e);
        }
        return false;
    }
}
