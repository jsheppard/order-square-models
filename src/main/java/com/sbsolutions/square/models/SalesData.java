package com.sbsolutions.square.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SalesData {
    private LocalDate startDate;
    private LocalDate endDate;
    private LocationData location;
    private List<OrderData> orders;
    private BigDecimal totalAmount;
    private int totalOrderCount;

    public SalesData(LocalDate startDate, LocalDate endDate, LocationData location, List<OrderData> orders, BigDecimal totalAmount, int totalOrderCount) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
        this.orders = orders;
        this.totalAmount = totalAmount;
        this.totalOrderCount = totalOrderCount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocationData getLocation() {
        return location;
    }

    public void setLocation(LocationData location) {
        this.location = location;
    }

    public List<OrderData> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderData> orders) {
        this.orders = orders;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getTotalOrderCount() {
        return totalOrderCount;
    }

    public void setTotalOrderCount(int totalOrderCount) {
        this.totalOrderCount = totalOrderCount;
    }

    @Override
    public String toString() {
        return "SalesData{" +
                "startDate=" + startDate +
                ", endDate=" + endDate +
                ", location=" + location +
                ", orders=" + orders +
                ", totalAmount=" + totalAmount +
                ", totalOrderCount=" + totalOrderCount +
                '}';
    }
}
