package com.payflow.service;

import com.payflow.dao.DAOException;
import com.payflow.dao.TransactionDAO;
import com.payflow.dao.WalletDAO;
import com.payflow.model.Transaction;
import com.payflow.model.Wallet;
import com.payflow.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service layer orchestrating Wallet and Financial Transaction business logic with JDBC transaction safety.
 */
public class WalletService {

    private static final Logger LOGGER = Logger.getLogger(WalletService.class.getName());
    private final WalletDAO walletDAO;
    private final TransactionDAO transactionDAO;

    public WalletService() {
        this.walletDAO = new WalletDAO();
        this.transactionDAO = new TransactionDAO();
    }

    public WalletService(WalletDAO walletDAO, TransactionDAO transactionDAO) {
        this.walletDAO = walletDAO;
        this.transactionDAO = transactionDAO;
    }

    /**
     * Custom Exception for Wallet operational errors.
     */
    public static class WalletException extends Exception {
        public WalletException(String message) {
            super(message);
        }
    }

    /**
     * Retrieves the current wallet for a given user.
     *
     * @param userId user primary key ID
     * @return Wallet model object
     * @throws WalletException if wallet cannot be retrieved
     */
    public Wallet getWallet(Long userId) throws WalletException {
        if (userId == null) {
            throw new WalletException("Invalid user identification.");
        }
        try {
            Wallet wallet = walletDAO.getWalletByUserId(userId);
            if (wallet == null) {
                throw new WalletException("Wallet record not found for user.");
            }
            return wallet;
        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Error retrieving wallet for user: " + userId, e);
            throw new WalletException("Failed to retrieve wallet information.");
        }
    }

    /**
     * Deposits money into user's wallet and records transaction within an atomic JDBC transaction.
     *
     * @param userId  user primary key ID
     * @param amount  deposit amount (must be > 0)
     * @param remarks deposit description
     * @return updated Wallet entity
     * @throws WalletException if amount is invalid or transaction fails
     */
    public Wallet addMoney(Long userId, BigDecimal amount, String remarks) throws WalletException {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new WalletException("Deposit amount must be greater than 0.");
        }

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start JDBC transaction

            // 1. Retrieve current wallet
            Wallet wallet = walletDAO.getWalletByUserId(conn, userId);
            if (wallet == null) {
                conn.rollback();
                throw new WalletException("Wallet not found.");
            }

            // 2. Calculate updated balance
            BigDecimal newBalance = wallet.getBalance().add(amount);

            // 3. Update wallet balance
            boolean walletUpdated = walletDAO.updateBalance(conn, wallet.getWalletId(), newBalance);
            if (!walletUpdated) {
                conn.rollback();
                throw new WalletException("Failed to update wallet balance.");
            }

            // 4. Create transaction record
            Transaction txn = new Transaction();
            txn.setSenderId(null); // System / External deposit
            txn.setReceiverId(userId);
            txn.setAmount(amount);
            txn.setTransactionType(Transaction.TransactionType.ADD_MONEY);
            txn.setStatus(Transaction.TransactionStatus.SUCCESS);
            txn.setRemarks(remarks != null && !remarks.trim().isEmpty() ? remarks.trim() : "Deposit / Add Money");

            boolean txnCreated = transactionDAO.createTransaction(conn, txn);
            if (!txnCreated) {
                conn.rollback();
                throw new WalletException("Failed to record transaction.");
            }

            // Commit transaction
            conn.commit();
            LOGGER.info("Add money successful for user " + userId + ": +" + amount);

            wallet.setBalance(newBalance);
            return wallet;

        } catch (SQLException | DAOException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    LOGGER.log(Level.SEVERE, "Error rolling back transaction", rollbackEx);
                }
            }
            LOGGER.log(Level.SEVERE, "Error executing add money for user: " + userId, e);
            throw new WalletException("System error occurred while processing deposit.");
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    LOGGER.log(Level.WARNING, "Failed to close database connection", e);
                }
            }
        }
    }

    /**
     * Withdraws money from user's wallet ensuring balance validation within an atomic JDBC transaction.
     *
     * @param userId  user primary key ID
     * @param amount  withdrawal amount (must be > 0 and <= available balance)
     * @param remarks withdrawal description
     * @return updated Wallet entity
     * @throws WalletException if balance is insufficient or transaction fails
     */
    public Wallet withdrawMoney(Long userId, BigDecimal amount, String remarks) throws WalletException {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new WalletException("Withdrawal amount must be greater than 0.");
        }

        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start JDBC transaction

            // 1. Retrieve current wallet
            Wallet wallet = walletDAO.getWalletByUserId(conn, userId);
            if (wallet == null) {
                conn.rollback();
                throw new WalletException("Wallet not found.");
            }

            // 2. Validate sufficient balance (prevent negative balance)
            if (wallet.getBalance().compareTo(amount) < 0) {
                conn.rollback();
                throw new WalletException("Insufficient wallet balance. Available balance: $" + wallet.getBalance());
            }

            // 3. Calculate new balance
            BigDecimal newBalance = wallet.getBalance().subtract(amount);

            // 4. Update wallet balance
            boolean walletUpdated = walletDAO.updateBalance(conn, wallet.getWalletId(), newBalance);
            if (!walletUpdated) {
                conn.rollback();
                throw new WalletException("Failed to update wallet balance.");
            }

            // 5. Create transaction record
            Transaction txn = new Transaction();
            txn.setSenderId(userId);
            txn.setReceiverId(null); // External withdrawal
            txn.setAmount(amount);
            txn.setTransactionType(Transaction.TransactionType.WITHDRAW);
            txn.setStatus(Transaction.TransactionStatus.SUCCESS);
            txn.setRemarks(remarks != null && !remarks.trim().isEmpty() ? remarks.trim() : "Account Withdrawal");

            boolean txnCreated = transactionDAO.createTransaction(conn, txn);
            if (!txnCreated) {
                conn.rollback();
                throw new WalletException("Failed to record transaction.");
            }

            // Commit transaction
            conn.commit();
            LOGGER.info("Withdrawal successful for user " + userId + ": -" + amount);

            wallet.setBalance(newBalance);
            return wallet;

        } catch (SQLException | DAOException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    LOGGER.log(Level.SEVERE, "Error rolling back transaction", rollbackEx);
                }
            }
            LOGGER.log(Level.SEVERE, "Error executing withdrawal for user: " + userId, e);
            throw new WalletException("System error occurred while processing withdrawal.");
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    LOGGER.log(Level.WARNING, "Failed to close database connection", e);
                }
            }
        }
    }

    /**
     * Fetches recent transactions for a user.
     *
     * @param userId user primary key ID
     * @param limit  maximum number of records
     * @return List of Transaction entities
     */
    public List<Transaction> getRecentTransactions(Long userId, int limit) throws WalletException {
        try {
            return transactionDAO.getRecentTransactionsByUserId(userId, limit);
        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Error fetching recent transactions for user: " + userId, e);
            throw new WalletException("Unable to load transaction history.");
        }
    }

    public BigDecimal getTotalIncome(Long userId) {
        try {
            return transactionDAO.getTotalIncomeByUserId(userId);
        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Error getting income for user: " + userId, e);
            return BigDecimal.ZERO;
        }
    }

    public BigDecimal getTotalExpenses(Long userId) {
        try {
            return transactionDAO.getTotalExpensesByUserId(userId);
        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Error getting expenses for user: " + userId, e);
            return BigDecimal.ZERO;
        }
    }

    public List<TransactionDAO.MonthlySpending> getMonthlySpending(Long userId) {
        try {
            return transactionDAO.getMonthlySpendingByUserId(userId);
        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Error getting monthly spending for user: " + userId, e);
            return java.util.Collections.emptyList();
        }
    }

    public String getTopCategory(Long userId) {
        try {
            return transactionDAO.getTopCategoryByUserId(userId);
        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Error getting top category for user: " + userId, e);
            return "None";
        }
    }

    public BigDecimal getSavingsRate(Long userId) {
        BigDecimal income = getTotalIncome(userId);
        BigDecimal expenses = getTotalExpenses(userId);
        if (income == null || income.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal savings = income.subtract(expenses);
        if (savings.compareTo(BigDecimal.ZERO) <= 0) {
            return BigDecimal.ZERO;
        }
        return savings.multiply(new BigDecimal("100")).divide(income, 1, java.math.RoundingMode.HALF_UP);
    }

    public static class TransactionSearchResult {
        private List<Transaction> transactions;
        private int totalRecords;
        private int currentPage;
        private int totalPages;
        private int pageSize;

        public TransactionSearchResult(List<Transaction> transactions, int totalRecords, int currentPage, int pageSize) {
            this.transactions = transactions;
            this.totalRecords = totalRecords;
            this.currentPage = currentPage;
            this.pageSize = pageSize;
            this.totalPages = (int) Math.ceil((double) totalRecords / pageSize);
            if (this.totalPages == 0) this.totalPages = 1;
        }

        public List<Transaction> getTransactions() { return transactions; }
        public int getTotalRecords() { return totalRecords; }
        public int getCurrentPage() { return currentPage; }
        public int getTotalPages() { return totalPages; }
        public int getPageSize() { return pageSize; }
        public boolean isHasPrevious() { return currentPage > 1; }
        public boolean isHasNext() { return currentPage < totalPages; }
    }

    public TransactionSearchResult searchTransactions(
            Long userId,
            String keyword,
            String type,
            String status,
            String dateRange,
            String startDate,
            String endDate,
            BigDecimal minAmount,
            BigDecimal maxAmount,
            String sort,
            int page,
            int pageSize) {

        try {
            int totalRecords = transactionDAO.countSearchAndFilterTransactions(
                userId, keyword, type, status, dateRange, startDate, endDate, minAmount, maxAmount
            );
            List<Transaction> list = transactionDAO.searchAndFilterTransactions(
                userId, keyword, type, status, dateRange, startDate, endDate, minAmount, maxAmount, sort, page, pageSize
            );
            return new TransactionSearchResult(list, totalRecords, page, pageSize);
        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Error searching transactions for user: " + userId, e);
            return new TransactionSearchResult(java.util.Collections.emptyList(), 0, 1, pageSize);
        }
    }
}
