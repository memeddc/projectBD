package com.example.projectbd.beans;

public class PaymentObject {
    private double paymentAmount;
    private double change;
    private double totalPrice;
    private int fxPoint;

    public PaymentObject(double paymentAmount, double change, double totalPrice, int fxPoint) {
        this.paymentAmount = paymentAmount;
        this.change = change;
        this.totalPrice = totalPrice;
        this.fxPoint = fxPoint;
    }

    public PaymentObject() {
    }

    public double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public double getChange() {
        return change;
    }

    public void setChange(double change) {
        this.change = change;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public int getFxPoint() {
        return fxPoint;
    }

    public void setFxPoint(int fxPoint) {
        this.fxPoint = fxPoint;
    }
}
