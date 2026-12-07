package com.sbsolutions.square.models;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

public class OrderData {
    private String orderId;
    private ZonedDateTime createdAt;
    private String state;
    private BigDecimal totalAmount;
    private BigDecimal lineItemsTotal;
    private BigDecimal totalTaxes;
    private BigDecimal processingFees;
    private CustomerData customer;
    private List<LineItemData> lineItems;
    private List<DiscountData> discounts;
    private List<TaxData> taxes;

    public OrderData(String orderId, ZonedDateTime createdAt, String state, BigDecimal totalAmount,
                     CustomerData customer, List<LineItemData> lineItems, List<DiscountData> discounts, List<TaxData> taxes) {
        this.orderId = orderId;
        this.createdAt = createdAt;
        this.state = state;
        this.totalAmount = totalAmount;
        this.lineItemsTotal = BigDecimal.ZERO;
        this.totalTaxes = BigDecimal.ZERO;
        this.processingFees = BigDecimal.ZERO;
        this.customer = customer;
        this.lineItems = lineItems;
        this.discounts = discounts;
        this.taxes = taxes;
    }

    public OrderData(String orderId, ZonedDateTime createdAt, String state, BigDecimal totalAmount,
                     BigDecimal processingFees, CustomerData customer, List<LineItemData> lineItems, List<DiscountData> discounts, List<TaxData> taxes) {
        this.orderId = orderId;
        this.createdAt = createdAt;
        this.state = state;
        this.totalAmount = totalAmount;
        this.lineItemsTotal = BigDecimal.ZERO;
        this.totalTaxes = BigDecimal.ZERO;
        this.processingFees = processingFees;
        this.customer = customer;
        this.lineItems = lineItems;
        this.discounts = discounts;
        this.taxes = taxes;
    }

    // Deprecated: Use the constructor with totalTaxes parameter
    @Deprecated
    public OrderData(String orderId, ZonedDateTime createdAt, String state, BigDecimal totalAmount,
                     BigDecimal lineItemsTotal, BigDecimal processingFees, CustomerData customer,
                     List<LineItemData> lineItems, List<DiscountData> discounts, List<TaxData> taxes) {
        this(orderId, createdAt, state, totalAmount, lineItemsTotal, BigDecimal.ZERO, processingFees, customer, lineItems, discounts, taxes);
    }

    public OrderData(String orderId, ZonedDateTime createdAt, String state, BigDecimal totalAmount,
                     BigDecimal lineItemsTotal, BigDecimal totalTaxes, BigDecimal processingFees, CustomerData customer,
                     List<LineItemData> lineItems, List<DiscountData> discounts, List<TaxData> taxes) {
        this.orderId = orderId;
        this.createdAt = createdAt;
        this.state = state;
        this.totalAmount = totalAmount;
        this.lineItemsTotal = lineItemsTotal;
        this.totalTaxes = totalTaxes;
        this.processingFees = processingFees;
        this.customer = customer;
        this.lineItems = lineItems;
        this.discounts = discounts;
        this.taxes = taxes;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(ZonedDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getLineItemsTotal() {
        return lineItemsTotal;
    }

    public void setLineItemsTotal(BigDecimal lineItemsTotal) {
        this.lineItemsTotal = lineItemsTotal;
    }

    public BigDecimal getTotalTaxes() {
        return totalTaxes;
    }

    public void setTotalTaxes(BigDecimal totalTaxes) {
        this.totalTaxes = totalTaxes;
    }

    public CustomerData getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerData customer) {
        this.customer = customer;
    }

    public List<LineItemData> getLineItems() {
        return lineItems;
    }

    public void setLineItems(List<LineItemData> lineItems) {
        this.lineItems = lineItems;
    }

    public List<DiscountData> getDiscounts() {
        return discounts;
    }

    public void setDiscounts(List<DiscountData> discounts) {
        this.discounts = discounts;
    }

    public List<TaxData> getTaxes() {
        return taxes;
    }

    public void setTaxes(List<TaxData> taxes) {
        this.taxes = taxes;
    }

    public BigDecimal getProcessingFees() {
        return processingFees;
    }

    public void setProcessingFees(BigDecimal processingFees) {
        this.processingFees = processingFees;
    }

    @Override
    public String toString() {
        return "OrderData{" +
                "orderId='" + orderId + '\'' +
                ", createdAt=" + createdAt +
                ", state='" + state + '\'' +
                ", totalAmount=" + totalAmount +
                ", customer=" + customer +
                ", lineItems=" + lineItems +
                ", discounts=" + discounts +
                ", taxes=" + taxes +
                '}';
    }
}
