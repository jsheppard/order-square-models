package com.sbsolutions.square.models;

import java.math.BigDecimal;

public class LineItemData {
    private String name;
    private String quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalAmount;
    private String note;
    private String catalogObjectId;

    public LineItemData(String name, String quantity, BigDecimal unitPrice, BigDecimal totalAmount,
                       String note, String catalogObjectId) {
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalAmount = totalAmount;
        this.note = note;
        this.catalogObjectId = catalogObjectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getCatalogObjectId() {
        return catalogObjectId;
    }

    public void setCatalogObjectId(String catalogObjectId) {
        this.catalogObjectId = catalogObjectId;
    }

    @Override
    public String toString() {
        return "LineItemData{" +
                "name='" + name + '\'' +
                ", quantity='" + quantity + '\'' +
                ", unitPrice=" + unitPrice +
                ", totalAmount=" + totalAmount +
                ", note='" + note + '\'' +
                ", catalogObjectId='" + catalogObjectId + '\'' +
                '}';
    }
}
