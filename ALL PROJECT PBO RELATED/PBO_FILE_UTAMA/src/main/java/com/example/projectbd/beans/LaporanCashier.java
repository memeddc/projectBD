package com.example.projectbd.beans;

public class LaporanCashier {
    private int id_cashier;
    private String name_cashier;
    private int total_customers;

    public LaporanCashier() {
    }

    public LaporanCashier(int id_cashier, String name_cashier, int total_customers) {
        this.id_cashier = id_cashier;
        this.name_cashier = name_cashier;
        this.total_customers = total_customers;
    }

    public int getId_cashier() {
        return id_cashier;
    }

    public void setId_cashier(int id_cashier) {
        this.id_cashier = id_cashier;
    }

    public String getName_cashier() {
        return name_cashier;
    }

    public void setName_cashier(String name_cashier) {
        this.name_cashier = name_cashier;
    }

    public int getTotal_customers() {
        return total_customers;
    }

    public void setTotal_customers(int total_customers) {
        this.total_customers = total_customers;
    }

    @Override
    public String toString() {
        return "LaporanCashier{" +
                "id_cashier=" + id_cashier +
                ", name_cashier='" + name_cashier + '\'' +
                ", total_customers=" + total_customers +
                '}';
    }
}