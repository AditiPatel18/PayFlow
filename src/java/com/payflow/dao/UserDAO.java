package com.payflow.dao;

import com.payflow.model.User;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;

/**
 * User Data Access Object providing database operations for the users and wallets tables.
 * Uses strictly PreparedStatement parameterization to prevent SQL injection and transaction safety.
 */
public class UserDAO extends BaseDAO {

    /**
     * Checks if an email address already exists in the database.
     *
     * @param email user email address
     * @return true if email exists, false otherwise
     * @throws DAOException if database access fails
     */
    public boolean emailExists(String email) throws DAOException {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email != null ? email.trim() : "");

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getLong(1) > 0;
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error checking email existence: " + email, e);
            throw new DAOException("Failed to check email availability", e);
        }
        return false;
    }

    /**
     * Registers a new customer and automatically initializes a wallet with balance 0.00
     * within a single database transaction.
     *
     * @param user User model object containing customer registration details
     * @return true if customer user and wallet created successfully
     * @throws DAOException if transaction fails or is rolled back
     */
    public boolean registerCustomer(User user) throws DAOException {
        String userSql = "INSERT INTO users (full_name, email, password_hash, phone, role, status) VALUES (?, ?, ?, ?, ?, ?)";
        String walletSql = "INSERT INTO wallets (user_id, balance) VALUES (?, ?)";

        Connection conn = null;
        PreparedStatement userStmt = null;
        PreparedStatement walletStmt = null;
        ResultSet generatedKeys = null;

        try {
            conn = getConnection();
            conn.setAutoCommit(false); // Begin transaction

            // 1. Insert user
            userStmt = conn.prepareStatement(userSql, Statement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, user.getFullName());
            userStmt.setString(2, user.getEmail());
            userStmt.setString(3, user.getPasswordHash());
            userStmt.setString(4, user.getPhone());
            userStmt.setString(5, user.getRole() != null ? user.getRole().name() : User.Role.CUSTOMER.name());
            userStmt.setString(6, user.getStatus() != null ? user.getStatus().name() : User.Status.ACTIVE.name());

            int affectedRows = userStmt.executeUpdate();
            if (affectedRows == 0) {
                conn.rollback();
                throw new DAOException("Creating user failed, no rows inserted.");
            }

            // 2. Retrieve generated user_id
            generatedKeys = userStmt.getGeneratedKeys();
            long newUserId;
            if (generatedKeys.next()) {
                newUserId = generatedKeys.getLong(1);
                user.setUserId(newUserId);
            } else {
                conn.rollback();
                throw new DAOException("Creating user failed, no ID obtained.");
            }

            // 3. Insert wallet initialized to 0.00
            walletStmt = conn.prepareStatement(walletSql);
            walletStmt.setLong(1, newUserId);
            walletStmt.setBigDecimal(2, BigDecimal.ZERO);

            int walletRows = walletStmt.executeUpdate();
            if (walletRows == 0) {
                conn.rollback();
                throw new DAOException("Creating user wallet failed.");
            }

            conn.commit(); // Commit transaction
            return true;

        } catch (SQLException e) {
            rollback(conn);
            logger.log(Level.SEVERE, "Error registering customer: " + user.getEmail(), e);
            throw new DAOException("Database error during customer registration", e);
        } finally {
            closeResources(null, walletStmt, null);
            closeResources(conn, userStmt, generatedKeys);
        }
    }

    /**
     * Finds a User record by email address for authentication verification.
     *
     * @param email target user email
     * @return User model object or null if not found
     * @throws DAOException if database access fails
     */
    public User findByEmail(String email) throws DAOException {
        String sql = "SELECT user_id, full_name, email, password_hash, phone, role, status, created_at " +
                     "FROM users WHERE email = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email != null ? email.trim() : "");

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToUser(rs);
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error querying user by email: " + email, e);
            throw new DAOException("Failed to find user by email", e);
        }
        return null;
    }

    /**
     * Finds a User record by primary key ID.
     *
     * @param userId user primary key ID
     * @return User model object or null if not found
     * @throws DAOException if database query fails
     */
    public User findById(Long userId) throws DAOException {
        String sql = "SELECT user_id, full_name, email, password_hash, phone, role, status, created_at " +
                     "FROM users WHERE user_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToUser(rs);
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error querying user by ID: " + userId, e);
            throw new DAOException("Failed to find user by ID", e);
        }
        return null;
    }

    /**
     * Counts total number of registered users.
     */
    public long countUsers() throws DAOException {
        String sql = "SELECT COUNT(*) FROM users";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error counting total users", e);
            throw new DAOException("Failed to count users", e);
        }
        return 0;
    }

    /**
     * Helper mapper converting ResultSet row into User entity object.
     */
    private User mapRowToUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setUserId(rs.getLong("user_id"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setPhone(rs.getString("phone"));

        String roleStr = rs.getString("role");
        if (roleStr != null) {
            user.setRole(User.Role.valueOf(roleStr));
        }

        String statusStr = rs.getString("status");
        if (statusStr != null) {
            user.setStatus(User.Status.valueOf(statusStr));
        }

        user.setCreatedAt(rs.getTimestamp("created_at"));
        return user;
    }

    /**
     * Updates user password hash in database.
     *
     * @param userId user primary key ID
     * @param newPasswordHash new PBKDF2 hashed password string
     * @return true if updated successfully
     * @throws DAOException if database update fails
     */
    public boolean updatePassword(Long userId, String newPasswordHash) throws DAOException {
        String sql = "UPDATE users SET password_hash = ? WHERE user_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newPasswordHash);
            stmt.setLong(2, userId);

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating password for user_id: " + userId, e);
            throw new DAOException("Failed to update user password", e);
        }
    }
}
