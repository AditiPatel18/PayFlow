package com.payflow.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Model Entity representing a Financial Transaction in PayFlow.
 */
public class Transaction implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum TransactionType {
        TRANSFER, ADD_MONEY, WITHDRAW
    }

    public enum TransactionStatus {
        SUCCESS, FAILED, PENDING
    }

    private Long transactionId;
    private Long senderId;
    private Long receiverId;
    private BigDecimal amount;
    private TransactionType transactionType;
    private TransactionStatus status;
    private String remarks;
    private Timestamp createdAt;

    public Transaction() {
    }

    public Transaction(Long transactionId, Long senderId, Long receiverId, BigDecimal amount,
                       TransactionType transactionType, TransactionStatus status, String remarks, Timestamp createdAt) {
        this.transactionId = transactionId;
        this.senderId = senderId;
        this.receiverId = receiverId;
        this.amount = amount;
        this.transactionType = transactionType;
        this.status = status;
        this.remarks = remarks;
        this.createdAt = createdAt;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Long getSenderId() {
        return senderId;
    }

    public void setSenderId(Long senderId) {
        this.senderId = senderId;
    }

    public Long getReceiverId() {
        return receiverId;
    }

    public void setReceiverId(Long receiverId) {
        this.receiverId = receiverId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", senderId=" + senderId +
                ", receiverId=" + receiverId +
                ", amount=" + amount +
                ", transactionType=" + transactionType +
                ", status=" + status +
                ", remarks='" + remarks + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
