package com.payflow.dao;

import com.payflow.model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

/**
 * Transaction Data Access Object providing database operations for the transactions table.
 * Uses strictly PreparedStatement parameterization to record and retrieve financial events.
 */
public class TransactionDAO extends BaseDAO {

    /**
     * Inserts a transaction record into the database using an active transactional connection.
     *
     * @param conn        active Connection
     * @param transaction Transaction entity
     * @return true if inserted successfully
     * @throws DAOException if database insert fails
     */
    public boolean createTransaction(Connection conn, Transaction transaction) throws DAOException {
        String sql = "INSERT INTO transactions (sender_id, receiver_id, amount, transaction_type, status, remarks) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            if (transaction.getSenderId() != null) {
                stmt.setLong(1, transaction.getSenderId());
            } else {
                stmt.setNull(1, Types.BIGINT);
            }

            if (transaction.getReceiverId() != null) {
                stmt.setLong(2, transaction.getReceiverId());
            } else {
                stmt.setNull(2, Types.BIGINT);
            }

            stmt.setBigDecimal(3, transaction.getAmount());
            stmt.setString(4, transaction.getTransactionType().name());
            stmt.setString(5, transaction.getStatus().name());
            stmt.setString(6, transaction.getRemarks());

            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error inserting transaction record", e);
            throw new DAOException("Failed to record transaction", e);
        }
    }

    /**
     * Retrieves the N most recent transactions associated with a given user.
     *
     * @param userId user primary key ID
     * @param limit  maximum number of transaction records to return
     * @return List of Transaction entities
     * @throws DAOException if database query fails
     */
    public List<Transaction> getRecentTransactionsByUserId(Long userId, int limit) throws DAOException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT transaction_id, sender_id, receiver_id, amount, transaction_type, status, remarks, created_at " +
                     "FROM transactions " +
                     "WHERE sender_id = ? OR receiver_id = ? " +
                     "ORDER BY created_at DESC, transaction_id DESC " +
                     "LIMIT ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, userId);
            stmt.setLong(2, userId);
            stmt.setInt(3, limit);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    transactions.add(mapRowToTransaction(rs));
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error retrieving recent transactions for user_id: " + userId, e);
            throw new DAOException("Failed to retrieve transaction history", e);
        }

        return transactions;
    }

    /**
     * Helper mapper converting ResultSet row into Transaction entity object.
     */
    private Transaction mapRowToTransaction(ResultSet rs) throws SQLException {
        Transaction txn = new Transaction();
        txn.setTransactionId(rs.getLong("transaction_id"));

        long senderId = rs.getLong("sender_id");
        txn.setSenderId(rs.wasNull() ? null : senderId);

        long receiverId = rs.getLong("receiver_id");
        txn.setReceiverId(rs.wasNull() ? null : receiverId);

        txn.setAmount(rs.getBigDecimal("amount"));

        String typeStr = rs.getString("transaction_type");
        if (typeStr != null) {
            txn.setTransactionType(Transaction.TransactionType.valueOf(typeStr));
        }

        String statusStr = rs.getString("status");
        if (statusStr != null) {
            txn.setStatus(Transaction.TransactionStatus.valueOf(statusStr));
        }

        txn.setRemarks(rs.getString("remarks"));
        txn.setCreatedAt(rs.getTimestamp("created_at"));

        return txn;
    }

    public static class MonthlySpending {
        private String monthName;
        private int monthNum;
        private java.math.BigDecimal totalAmount;

        public MonthlySpending(String monthName, int monthNum, java.math.BigDecimal totalAmount) {
            this.monthName = monthName;
            this.monthNum = monthNum;
            this.totalAmount = totalAmount;
        }

        public String getMonthName() { return monthName; }
        public int getMonthNum() { return monthNum; }
        public java.math.BigDecimal getTotalAmount() { return totalAmount; }
    }

    public java.math.BigDecimal getTotalIncomeByUserId(Long userId) throws DAOException {
        String sql = "SELECT COALESCE(SUM(amount), 0.00) FROM transactions WHERE receiver_id = ? AND status = 'SUCCESS'";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    java.math.BigDecimal val = rs.getBigDecimal(1);
                    return val != null ? val : java.math.BigDecimal.ZERO;
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error calculating total income for user_id: " + userId, e);
            throw new DAOException("Failed to calculate total income", e);
        }
        return java.math.BigDecimal.ZERO;
    }

    public java.math.BigDecimal getTotalExpensesByUserId(Long userId) throws DAOException {
        String sql = "SELECT COALESCE(SUM(amount), 0.00) FROM transactions WHERE sender_id = ? AND status = 'SUCCESS'";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    java.math.BigDecimal val = rs.getBigDecimal(1);
                    return val != null ? val : java.math.BigDecimal.ZERO;
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error calculating total expenses for user_id: " + userId, e);
            throw new DAOException("Failed to calculate total expenses", e);
        }
        return java.math.BigDecimal.ZERO;
    }

    public List<MonthlySpending> getMonthlySpendingByUserId(Long userId) throws DAOException {
        List<MonthlySpending> list = new ArrayList<>();
        String sql = "SELECT DATE_FORMAT(created_at, '%b') as month_name, MONTH(created_at) as month_num, COALESCE(SUM(amount), 0.00) as total_amount " +
                     "FROM transactions " +
                     "WHERE sender_id = ? AND status = 'SUCCESS' " +
                     "GROUP BY month_name, month_num " +
                     "ORDER BY month_num ASC";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(new MonthlySpending(
                        rs.getString("month_name"),
                        rs.getInt("month_num"),
                        rs.getBigDecimal("total_amount")
                    ));
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error fetching monthly spending for user_id: " + userId, e);
            throw new DAOException("Failed to fetch monthly spending data", e);
        }
        return list;
    }

    public String getTopCategoryByUserId(Long userId) throws DAOException {
        String sql = "SELECT transaction_type, COUNT(*) as cnt FROM transactions WHERE sender_id = ? AND status = 'SUCCESS' GROUP BY transaction_type ORDER BY cnt DESC LIMIT 1";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("transaction_type");
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error getting top category for user_id: " + userId, e);
        }
        return "None";
    }

    public List<Transaction> searchAndFilterTransactions(
            Long userId,
            String keyword,
            String type,
            String status,
            String dateRange,
            String startDate,
            String endDate,
            java.math.BigDecimal minAmount,
            java.math.BigDecimal maxAmount,
            String sort,
            int page,
            int pageSize) throws DAOException {

        List<Transaction> transactions = new ArrayList<>();
        List<Object> params = new ArrayList<>();

        StringBuilder sql = new StringBuilder(
            "SELECT transaction_id, sender_id, receiver_id, amount, transaction_type, status, remarks, created_at " +
            "FROM transactions WHERE (sender_id = ? OR receiver_id = ?) "
        );
        params.add(userId);
        params.add(userId);

        appendFilterConditions(sql, params, userId, keyword, type, status, dateRange, startDate, endDate, minAmount, maxAmount);

        if ("OLDEST".equalsIgnoreCase(sort)) {
            sql.append("ORDER BY created_at ASC, transaction_id ASC ");
        } else if ("HIGHEST".equalsIgnoreCase(sort)) {
            sql.append("ORDER BY amount DESC, created_at DESC ");
        } else if ("LOWEST".equalsIgnoreCase(sort)) {
            sql.append("ORDER BY amount ASC, created_at DESC ");
        } else {
            sql.append("ORDER BY created_at DESC, transaction_id DESC ");
        }

        int offset = (page - 1) * pageSize;
        if (offset < 0) offset = 0;
        sql.append("LIMIT ? OFFSET ?");
        params.add(pageSize);
        params.add(offset);

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                Object p = params.get(i);
                if (p instanceof Long) {
                    stmt.setLong(i + 1, (Long) p);
                } else if (p instanceof Integer) {
                    stmt.setInt(i + 1, (Integer) p);
                } else if (p instanceof java.math.BigDecimal) {
                    stmt.setBigDecimal(i + 1, (java.math.BigDecimal) p);
                } else {
                    stmt.setString(i + 1, (String) p);
                }
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    transactions.add(mapRowToTransaction(rs));
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error searching transactions for user_id: " + userId, e);
            throw new DAOException("Failed to search transaction history", e);
        }

        return transactions;
    }

    public int countSearchAndFilterTransactions(
            Long userId,
            String keyword,
            String type,
            String status,
            String dateRange,
            String startDate,
            String endDate,
            java.math.BigDecimal minAmount,
            java.math.BigDecimal maxAmount) throws DAOException {

        List<Object> params = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT COUNT(*) FROM transactions WHERE (sender_id = ? OR receiver_id = ?) "
        );
        params.add(userId);
        params.add(userId);

        appendFilterConditions(sql, params, userId, keyword, type, status, dateRange, startDate, endDate, minAmount, maxAmount);

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                Object p = params.get(i);
                if (p instanceof Long) {
                    stmt.setLong(i + 1, (Long) p);
                } else if (p instanceof Integer) {
                    stmt.setInt(i + 1, (Integer) p);
                } else if (p instanceof java.math.BigDecimal) {
                    stmt.setBigDecimal(i + 1, (java.math.BigDecimal) p);
                } else {
                    stmt.setString(i + 1, (String) p);
                }
            }

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error counting search transactions for user_id: " + userId, e);
            throw new DAOException("Failed to count transaction history", e);
        }
        return 0;
    }

    private void appendFilterConditions(
            StringBuilder sql,
            List<Object> params,
            Long userId,
            String keyword,
            String type,
            String status,
            String dateRange,
            String startDate,
            String endDate,
            java.math.BigDecimal minAmount,
            java.math.BigDecimal maxAmount) {

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append("AND (LOWER(remarks) LIKE ? OR LOWER(transaction_type) LIKE ? OR CAST(transaction_id AS CHAR) LIKE ?) ");
            String term = "%" + keyword.trim().toLowerCase() + "%";
            params.add(term);
            params.add(term);
            params.add(term);
        }

        if (type != null && !type.trim().isEmpty() && !"ALL".equalsIgnoreCase(type)) {
            if ("ADD_MONEY".equalsIgnoreCase(type)) {
                sql.append("AND transaction_type = 'ADD_MONEY' ");
            } else if ("WITHDRAW".equalsIgnoreCase(type)) {
                sql.append("AND transaction_type = 'WITHDRAW' ");
            } else if ("TRANSFER_SENT".equalsIgnoreCase(type)) {
                sql.append("AND (transaction_type = 'TRANSFER' AND sender_id = ?) ");
                params.add(userId);
            } else if ("TRANSFER_RECEIVED".equalsIgnoreCase(type)) {
                sql.append("AND (transaction_type = 'TRANSFER' AND receiver_id = ?) ");
                params.add(userId);
            }
        }

        if (status != null && !status.trim().isEmpty() && !"ALL".equalsIgnoreCase(status)) {
            sql.append("AND status = ? ");
            params.add(status.trim().toUpperCase());
        }

        if (dateRange != null && !dateRange.trim().isEmpty() && !"ALL".equalsIgnoreCase(dateRange)) {
            if ("TODAY".equalsIgnoreCase(dateRange)) {
                sql.append("AND DATE(created_at) = CURRENT_DATE() ");
            } else if ("LAST_7_DAYS".equalsIgnoreCase(dateRange)) {
                sql.append("AND created_at >= DATE_SUB(NOW(), INTERVAL 7 DAY) ");
            } else if ("LAST_30_DAYS".equalsIgnoreCase(dateRange)) {
                sql.append("AND created_at >= DATE_SUB(NOW(), INTERVAL 30 DAY) ");
            } else if ("CUSTOM".equalsIgnoreCase(dateRange)) {
                if (startDate != null && !startDate.trim().isEmpty()) {
                    sql.append("AND created_at >= ? ");
                    params.add(startDate.trim() + " 00:00:00");
                }
                if (endDate != null && !endDate.trim().isEmpty()) {
                    sql.append("AND created_at <= ? ");
                    params.add(endDate.trim() + " 23:59:59");
                }
            }
        }

        if (minAmount != null) {
            sql.append("AND amount >= ? ");
            params.add(minAmount);
        }
        if (maxAmount != null) {
            sql.append("AND amount <= ? ");
            params.add(maxAmount);
        }
    }
}
