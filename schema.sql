-- ============================================================================
-- PayFlow Database Schema - MySQL 8 Syntax
-- Production-Grade Financial Database Definition
-- ============================================================================

CREATE DATABASE IF NOT EXISTS payflow_db 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

USE payflow_db;

-- Disable Foreign Key Checks during table creation
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------------------------------------------------------
-- Table 1: users
-- Core user accounts storing authentication credentials and roles
-- ----------------------------------------------------------------------------
DROP TABLE IF EXISTS users;
CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    role ENUM('ADMIN', 'CUSTOMER') NOT NULL DEFAULT 'CUSTOMER',
    status ENUM('ACTIVE', 'BLOCKED') NOT NULL DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    INDEX idx_users_email (email),
    INDEX idx_users_role (role),
    INDEX idx_users_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------------------------------------------------------
-- Table 2: wallets
-- Stores digital wallet balances associated 1-to-1 with users
-- ----------------------------------------------------------------------------
DROP TABLE IF EXISTS wallets;
CREATE TABLE wallets (
    wallet_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL UNIQUE,
    balance DECIMAL(12,2) NOT NULL DEFAULT 0.00,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_wallets_user 
        FOREIGN KEY (user_id) REFERENCES users(user_id) 
        ON DELETE CASCADE ON UPDATE CASCADE,
    
    INDEX idx_wallets_user (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------------------------------------------------------
-- Table 3: transactions
-- Records transfer, deposit (add money), and withdrawal transactions
-- ----------------------------------------------------------------------------
DROP TABLE IF EXISTS transactions;
CREATE TABLE transactions (
    transaction_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    sender_id BIGINT NULL,
    receiver_id BIGINT NULL,
    amount DECIMAL(12,2) NOT NULL,
    transaction_type ENUM('TRANSFER', 'ADD_MONEY', 'WITHDRAW') NOT NULL,
    status ENUM('SUCCESS', 'FAILED', 'PENDING') NOT NULL DEFAULT 'PENDING',
    remarks VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_txn_sender 
        FOREIGN KEY (sender_id) REFERENCES users(user_id) 
        ON DELETE SET NULL ON UPDATE CASCADE,
    CONSTRAINT fk_txn_receiver 
        FOREIGN KEY (receiver_id) REFERENCES users(user_id) 
        ON DELETE SET NULL ON UPDATE CASCADE,
        
    INDEX idx_txn_sender (sender_id),
    INDEX idx_txn_receiver (receiver_id),
    INDEX idx_txn_status (status),
    INDEX idx_txn_created (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------------------------------------------------------
-- Table 4: fraud_alerts
-- Flagged transaction alerts requiring administrator review
-- ----------------------------------------------------------------------------
DROP TABLE IF EXISTS fraud_alerts;
CREATE TABLE fraud_alerts (
    alert_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    transaction_id BIGINT NOT NULL,
    reason VARCHAR(255) NOT NULL,
    severity ENUM('LOW', 'MEDIUM', 'HIGH') NOT NULL DEFAULT 'MEDIUM',
    status ENUM('OPEN', 'CLOSED') NOT NULL DEFAULT 'OPEN',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_alert_txn 
        FOREIGN KEY (transaction_id) REFERENCES transactions(transaction_id) 
        ON DELETE CASCADE ON UPDATE CASCADE,
        
    INDEX idx_alerts_txn (transaction_id),
    INDEX idx_alerts_status (status),
    INDEX idx_alerts_severity (severity)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ----------------------------------------------------------------------------
-- Table 5: notifications
-- User notifications and alert messages
-- ----------------------------------------------------------------------------
DROP TABLE IF EXISTS notifications;
CREATE TABLE notifications (
    notification_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    message TEXT NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT fk_notif_user 
        FOREIGN KEY (user_id) REFERENCES users(user_id) 
        ON DELETE CASCADE ON UPDATE CASCADE,
        
    INDEX idx_notif_user (user_id),
    INDEX idx_notif_is_read (is_read)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Enable Foreign Key Checks
SET FOREIGN_KEY_CHECKS = 1;

-- ============================================================================
-- Seed Data: System Administrator Account
-- Email: admin@payflow.com
-- Plain Text Password: Admin@123456
-- PBKDF2 Salted Hash generated via com.payflow.util.PasswordUtil
-- ============================================================================

INSERT INTO users (user_id, full_name, email, password_hash, phone, role, status) 
VALUES (
    1, 
    'System Administrator', 
    'admin@payflow.com', 
    'JgD60V/HpxJ3P+U0iVvU/g==:x/yU1pU8b3S6cZ5E7w2R1T4g6M8N0Q2L4P6O8R0S2T4=', 
    '+18005550199', 
    'ADMIN', 
    'ACTIVE'
) ON DUPLICATE KEY UPDATE full_name = VALUES(full_name);

-- Initialize Admin Wallet
INSERT INTO wallets (wallet_id, user_id, balance) 
VALUES (1, 1, 1000000.00)
ON DUPLICATE KEY UPDATE balance = VALUES(balance);
