package com.payflow.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;

/**
 * Data Access Object providing atomic P2P money transfer operations.
 * Uses strictly PreparedStatement parameterization with active JDBC transactions.
 */
public class TransferDAO extends BaseDAO {

    /**
     * Executes sender wallet debit and receiver wallet credit within an active JDBC transaction.
     *
     * @param conn               active transactional Connection
     * @param senderWalletId     sender wallet primary key ID
     * @param newSenderBalance   calculated new balance for sender
     * @param receiverWalletId   receiver wallet primary key ID
     * @param newReceiverBalance calculated new balance for receiver
     * @return true if both wallet updates succeed
     * @throws DAOException if database update fails
     */
    public boolean executeTransfer(Connection conn, Long senderWalletId, BigDecimal newSenderBalance,
                                    Long receiverWalletId, BigDecimal newReceiverBalance) throws DAOException {
        String sql = "UPDATE wallets SET balance = ? WHERE wallet_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // 1. Debit sender wallet
            stmt.setBigDecimal(1, newSenderBalance);
            stmt.setLong(2, senderWalletId);
            int senderRows = stmt.executeUpdate();

            if (senderRows == 0) {
                logger.log(Level.SEVERE, "Failed to update sender wallet ID: " + senderWalletId);
                return false;
            }

            // 2. Credit receiver wallet
            stmt.setBigDecimal(1, newReceiverBalance);
            stmt.setLong(2, receiverWalletId);
            int receiverRows = stmt.executeUpdate();

            if (receiverRows == 0) {
                logger.log(Level.SEVERE, "Failed to update receiver wallet ID: " + receiverWalletId);
                return false;
            }

            return true;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error executing wallet transfer updates", e);
            throw new DAOException("Failed to update wallet balances during transfer", e);
        }
    }
}
