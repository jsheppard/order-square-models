package com.sbsolutions.square.models;

import java.math.BigDecimal;

public class DiscountData {
    private String name;
    private BigDecimal amount;
    private String type;
    private String discountId;
    private String scope;

    public DiscountData(String name, BigDecimal amount, String type, String discountId, String scope) {
        this.name = name;
        this.amount = amount;
        this.type = type;
        this.discountId = discountId;
        this.scope = scope;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDiscountId() {
        return discountId;
    }

    public void setDiscountId(String discountId) {
        this.discountId = discountId;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    @Override
    public String toString() {
        return "DiscountData{" +
                "name='" + name + '\'' +
                ", amount=" + amount +
                ", type='" + type + '\'' +
                ", discountId='" + discountId + '\'' +
                ", scope='" + scope + '\'' +
                '}';
    }
}
