package com.sbsolutions.square.models;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public class PaymentData {
    private String paymentId;
    private String orderId;
    private ZonedDateTime createdAt;
    private BigDecimal amount;
    private BigDecimal processingFee;

    public PaymentData(String paymentId, String orderId, ZonedDateTime createdAt, BigDecimal amount, BigDecimal processingFee) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.createdAt = createdAt;
        this.amount = amount;
        this.processingFee = processingFee;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getOrderId() {
        return orderId;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getProcessingFee() {
        return processingFee;
    }

    @Override
    public String toString() {
        return "PaymentData{" +
                "paymentId='" + paymentId + '\'' +
                ", orderId='" + orderId + '\'' +
                ", createdAt=" + createdAt +
                ", amount=" + amount +
                ", processingFee=" + processingFee +
                '}';
    }
}
