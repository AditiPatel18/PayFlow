package com.payflow.dao;

import com.payflow.model.Wallet;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;

/**
 * Wallet Data Access Object providing database operations for the wallets table.
 * Strictly uses PreparedStatement parameterization to prevent SQL injection.
 */
public class WalletDAO extends BaseDAO {

    /**
     * Retrieves a user's wallet by user_id using a new database connection.
     *
     * @param userId user primary key ID
     * @return Wallet entity or null if not found
     * @throws DAOException if database access fails
     */
    public Wallet getWalletByUserId(Long userId) throws DAOException {
        try (Connection conn = getConnection()) {
            return getWalletByUserId(conn, userId);
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error obtaining connection for wallet lookup: " + userId, e);
            throw new DAOException("Failed to retrieve user wallet", e);
        }
    }

    /**
     * Retrieves a user's wallet using an existing active transactional connection.
     *
     * @param conn   active Connection
     * @param userId user primary key ID
     * @return Wallet entity or null if not found
     * @throws DAOException if database query fails
     */
    public Wallet getWalletByUserId(Connection conn, Long userId) throws DAOException {
        String sql = "SELECT wallet_id, user_id, balance, updated_at FROM wallets WHERE user_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, userId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapRowToWallet(rs);
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error querying wallet for user_id: " + userId, e);
            throw new DAOException("Failed to query wallet", e);
        }
        return null;
    }

    /**
     * Updates the wallet balance within an active JDBC transaction.
     *
     * @param conn       active transactional Connection
     * @param walletId   wallet primary key ID
     * @param newBalance updated balance amount
     * @return true if updated successfully
     * @throws DAOException if database update fails
     */
    public boolean updateBalance(Connection conn, Long walletId, BigDecimal newBalance) throws DAOException {
        String sql = "UPDATE wallets SET balance = ? WHERE wallet_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBigDecimal(1, newBalance);
            stmt.setLong(2, walletId);

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error updating wallet balance for wallet_id: " + walletId, e);
            throw new DAOException("Failed to update wallet balance", e);
        }
    }

    /**
     * Helper mapper converting ResultSet row into Wallet entity object.
     */
    private Wallet mapRowToWallet(ResultSet rs) throws SQLException {
        Wallet wallet = new Wallet();
        wallet.setWalletId(rs.getLong("wallet_id"));
        wallet.setUserId(rs.getLong("user_id"));
        wallet.setBalance(rs.getBigDecimal("balance"));
        wallet.setUpdatedAt(rs.getTimestamp("updated_at"));
        return wallet;
    }
}
