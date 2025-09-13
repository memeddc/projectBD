package com.example.projectbd.beans;

import java.time.LocalDate;

public class Order {
    private String customerName;
    private LocalDate orderDate;
    private int orderNumber;

    public Order(String customerName, LocalDate orderDate, int orderNumber) {
        this.customerName = customerName;
        this.orderDate = orderDate;
        this.orderNumber = orderNumber;
    }

    public Order() {
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }
}