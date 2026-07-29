package com.payflow.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Model Entity representing a User's Wallet in PayFlow.
 */
public class Wallet implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long walletId;
    private Long userId;
    private BigDecimal balance;
    private Timestamp updatedAt;

    public Wallet() {
    }

    public Wallet(Long walletId, Long userId, BigDecimal balance, Timestamp updatedAt) {
        this.walletId = walletId;
        this.userId = userId;
        this.balance = balance;
        this.updatedAt = updatedAt;
    }

    public Long getWalletId() {
        return walletId;
    }

    public void setWalletId(Long walletId) {
        this.walletId = walletId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Wallet{" +
                "walletId=" + walletId +
                ", userId=" + userId +
                ", balance=" + balance +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
