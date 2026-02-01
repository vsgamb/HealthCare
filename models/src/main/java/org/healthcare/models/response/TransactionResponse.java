package org.healthcare.models.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.healthcare.models.TransactionStatus;

import java.time.Instant;

public class TransactionResponse {

    @JsonProperty("transaction_id")
    private final String transactionId;

    @JsonProperty("order_id")
    private final String orderId;

    @JsonProperty("amount")
    private final double amount;

    @JsonProperty("status")
    private final TransactionStatus status;

    @JsonProperty("gateway")
    private final String gateway;

    @JsonProperty("created_at")
    private final Instant createdAt;

    private TransactionResponse(Builder builder) {
        this.transactionId = builder.transactionId;
        this.orderId = builder.orderId;
        this.amount = builder.amount;
        this.status = builder.status;
        this.gateway = builder.gateway;
        this.createdAt = builder.createdAt;
    }

    // Getters only (immutable DTO)

    public String getTransactionId() {
        return transactionId;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public String getGateway() {
        return gateway;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    // -------- Builder --------

    public static class Builder {

        private String transactionId;
        private String orderId;
        private double amount;
        private TransactionStatus status;
        private String gateway;
        private Instant createdAt;

        public Builder transactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }

        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        public Builder amount(double amount) {
            this.amount = amount;
            return this;
        }

        public Builder status(TransactionStatus status) {
            this.status = status;
            return this;
        }

        public Builder gateway(String gateway) {
            this.gateway = gateway;
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public TransactionResponse build() {
            return new TransactionResponse(this);
        }
    }
}
