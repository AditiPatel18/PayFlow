package com.payflow.model;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * Model Entity representing a Fraud Alert in PayFlow.
 */
public class FraudAlert implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum Severity {
        LOW, MEDIUM, HIGH
    }

    public enum Status {
        OPEN, CLOSED
    }

    private Long alertId;
    private Long transactionId;
    private String reason;
    private Severity severity;
    private Status status;
    private Timestamp createdAt;

    public FraudAlert() {
    }

    public FraudAlert(Long alertId, Long transactionId, String reason, Severity severity, Status status, Timestamp createdAt) {
        this.alertId = alertId;
        this.transactionId = transactionId;
        this.reason = reason;
        this.severity = severity;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getAlertId() {
        return alertId;
    }

    public void setAlertId(Long alertId) {
        this.alertId = alertId;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Severity getSeverity() {
        return severity;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "FraudAlert{" +
                "alertId=" + alertId +
                ", transactionId=" + transactionId +
                ", reason='" + reason + '\'' +
                ", severity=" + severity +
                ", status=" + status +
                ", createdAt=" + createdAt +
                '}';
    }
}
