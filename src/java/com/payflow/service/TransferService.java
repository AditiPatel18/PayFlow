package com.payflow.service;

import com.payflow.dao.DAOException;
import com.payflow.dao.TransactionDAO;
import com.payflow.dao.TransferDAO;
import com.payflow.dao.UserDAO;
import com.payflow.dao.WalletDAO;
import com.payflow.model.Transaction;
import com.payflow.model.User;
import com.payflow.model.Wallet;
import com.payflow.util.DBConnection;
import com.payflow.util.ValidationUtil;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service layer encapsulating Peer-to-Peer Money Transfer business logic with atomic JDBC transaction management.
 */
public class TransferService {

    private static final Logger LOGGER = Logger.getLogger(TransferService.class.getName());
    private final UserDAO userDAO;
    private final WalletDAO walletDAO;
    private final TransactionDAO transactionDAO;
    private final TransferDAO transferDAO;

    public TransferService() {
        this.userDAO = new UserDAO();
        this.walletDAO = new WalletDAO();
        this.transactionDAO = new TransactionDAO();
        this.transferDAO = new TransferDAO();
    }

    public TransferService(UserDAO userDAO, WalletDAO walletDAO, TransactionDAO transactionDAO, TransferDAO transferDAO) {
        this.userDAO = userDAO;
        this.walletDAO = walletDAO;
        this.transactionDAO = transactionDAO;
        this.transferDAO = transferDAO;
    }

    /**
     * Custom Exception for Money Transfer operations.
     */
    public static class TransferException extends Exception {
        public TransferException(String message) {
            super(message);
        }
    }

    /**
     * Validates receiver eligibility for fund transfers.
     *
     * @param receiverEmail email address of target receiver
     * @param senderId      user ID of sender initiating transfer
     * @return User model object of validated receiver
     * @throws TransferException if receiver does not exist, is blocked, or is the sender
     */
    public User validateReceiver(String receiverEmail, Long senderId) throws TransferException {
        if (ValidationUtil.isEmpty(receiverEmail) || !ValidationUtil.isValidEmail(receiverEmail)) {
            throw new TransferException("Please enter a valid receiver email address.");
        }

        String cleanEmail = receiverEmail.trim().toLowerCase();

        try {
            User receiver = userDAO.findByEmail(cleanEmail);
            if (receiver == null) {
                throw new TransferException("Receiver email '" + cleanEmail + "' is not registered.");
            }

            if (receiver.getUserId().equals(senderId)) {
                throw new TransferException("You cannot transfer money to your own account.");
            }

            if (receiver.getStatus() == User.Status.BLOCKED) {
                throw new TransferException("The recipient account is blocked and cannot receive funds.");
            }

            return receiver;

        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Database error validating receiver: " + cleanEmail, e);
            throw new TransferException("Failed to validate receiver information.");
        }
    }

    /**
     * Executes atomic P2P fund transfer between sender and receiver.
     *
     * @param senderId      user ID of sender
     * @param receiverEmail email address of receiver
     * @param amount        transfer amount (must be > 0 and <= available balance)
     * @param remarks       optional transaction remarks
     * @throws TransferException if validation fails or database transaction fails
     */
    public void transferMoney(Long senderId, String receiverEmail, BigDecimal amount, String remarks) throws TransferException {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new TransferException("Transfer amount must be greater than $0.00.");
        }

        // Validate receiver user details
        User receiver = validateReceiver(receiverEmail, senderId);

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Begin JDBC Transaction

            // 1. Fetch sender wallet & validate sufficient balance
            Wallet senderWallet = walletDAO.getWalletByUserId(conn, senderId);
            if (senderWallet == null) {
                conn.rollback();
                throw new TransferException("Sender wallet not found.");
            }

            if (senderWallet.getBalance().compareTo(amount) < 0) {
                conn.rollback();
                throw new TransferException("Insufficient wallet balance. Available: $" + senderWallet.getBalance());
            }

            // 2. Fetch receiver wallet
            Wallet receiverWallet = walletDAO.getWalletByUserId(conn, receiver.getUserId());
            if (receiverWallet == null) {
                conn.rollback();
                throw new TransferException("Receiver wallet not found.");
            }

            // 3. Compute new balances
            BigDecimal newSenderBalance = senderWallet.getBalance().subtract(amount);
            BigDecimal newReceiverBalance = receiverWallet.getBalance().add(amount);

            // 4. Atomic balance update (sender debit & receiver credit)
            boolean updated = transferDAO.executeTransfer(
                    conn,
                    senderWallet.getWalletId(), newSenderBalance,
                    receiverWallet.getWalletId(), newReceiverBalance
            );

            if (!updated) {
                conn.rollback();
                throw new TransferException("Failed to update wallet balances during transfer.");
            }

            // 5. Create single SUCCESS audit transaction record
            Transaction txn = new Transaction();
            txn.setSenderId(senderId);
            txn.setReceiverId(receiver.getUserId());
            txn.setAmount(amount);
            txn.setTransactionType(Transaction.TransactionType.TRANSFER);
            txn.setStatus(Transaction.TransactionStatus.SUCCESS);
            
            String defaultRemark = "Transfer to " + receiver.getFullName() + " (" + receiver.getEmail() + ")";
            txn.setRemarks(remarks != null && !remarks.trim().isEmpty() ? remarks.trim() : defaultRemark);

            boolean txnCreated = transactionDAO.createTransaction(conn, txn);
            if (!txnCreated) {
                conn.rollback();
                throw new TransferException("Failed to record transfer transaction.");
            }

            // Commit entire transaction
            conn.commit();
            LOGGER.info("Transfer successful: Sender " + senderId + " -> Receiver " + receiver.getUserId() + " ($" + amount + ")");

        } catch (SQLException | DAOException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    LOGGER.log(Level.SEVERE, "Error rolling back transfer transaction", rollbackEx);
                }
            }
            LOGGER.log(Level.SEVERE, "Error processing transfer for sender: " + senderId, e);
            throw new TransferException("System error occurred while processing money transfer.");
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    LOGGER.log(Level.WARNING, "Failed to close connection after transfer", e);
                }
            }
        }
    }
}
