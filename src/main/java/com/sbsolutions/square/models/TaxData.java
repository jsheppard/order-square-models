package com.sbsolutions.square.models;

import java.math.BigDecimal;

public class TaxData {
    private String name;
    private BigDecimal amount;
    private String type;
    private String taxId;
    private String scope;
    private BigDecimal percentage;

    public TaxData(String name, BigDecimal amount, String type, String taxId, String scope, BigDecimal percentage) {
        this.name = name;
        this.amount = amount;
        this.type = type;
        this.taxId = taxId;
        this.scope = scope;
        this.percentage = percentage;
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

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String getScope() {
        return scope;
    }

    public void setScope(String scope) {
        this.scope = scope;
    }

    public BigDecimal getPercentage() {
        return percentage;
    }

    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return "TaxData{" +
                "name='" + name + '\'' +
                ", amount=" + amount +
                ", type='" + type + '\'' +
                ", taxId='" + taxId + '\'' +
                ", scope='" + scope + '\'' +
                ", percentage=" + percentage +
                '}';
    }
}
