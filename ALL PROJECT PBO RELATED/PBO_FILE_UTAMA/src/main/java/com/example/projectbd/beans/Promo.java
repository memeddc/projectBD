package com.example.projectbd.beans;

public class Promo {
    private int id_promo;
    private String promo_name;
    private String start_date;
    private String end_date;
    private double discount_pct;
    private Integer beverage_id_beverage;       // FK tabel beverage
    private Integer category_bev_id_category;   // FK tabel category_bev
    private Integer payment_id_payment;         // FK tabel payment

    public Promo() {
    }

    public Promo(int id_promo, String promo_name, String start_date, String end_date, double discount_pct, Integer beverage_id_beverage, Integer category_bev_id_category, Integer payment_id_payment) {
        this.id_promo = id_promo;
        this.promo_name = promo_name;
        this.start_date = start_date;
        this.end_date = end_date;
        this.discount_pct = discount_pct;
        this.beverage_id_beverage = beverage_id_beverage;
        this.category_bev_id_category = category_bev_id_category;
        this.payment_id_payment = payment_id_payment;
    }

    // PAM
    public int getId_promo() {
        return id_promo;
    }

    public void setId_promo(int id_promo) {
        this.id_promo = id_promo;
    }

    public String getPromo_name() {
        return promo_name;
    }

    public void setPromo_name(String promo_name) {
        this.promo_name = promo_name;
    }

    public String getStart_date() {
        return start_date;
    }

    public void setStart_date(String start_date) {
        this.start_date = start_date;
    }

    public String getEnd_date() {
        return end_date;
    }

    public void setEnd_date(String end_date) {
        this.end_date = end_date;
    }

    public double getDiscount_pct() {
        return discount_pct;
    }

    public void setDiscount_pct(double discount_pct) {
        this.discount_pct = discount_pct;
    }

    public Integer getBeverage_id_beverage() {
        return beverage_id_beverage;
    }

    public void setBeverage_id_beverage(Integer beverage_id_beverage) {
        this.beverage_id_beverage = beverage_id_beverage;
    }

    public Integer getCategory_bev_id_category() {
        return category_bev_id_category;
    }

    public void setCategory_bev_id_category(Integer category_bev_id_category) {
        this.category_bev_id_category = category_bev_id_category;
    }

    public Integer getPayment_id_payment() {
        return payment_id_payment;
    }

    public void setPayment_id_payment(Integer payment_id_payment) {
        this.payment_id_payment = payment_id_payment;
    }


    // To String
    @Override
    public String toString() {
        return "Promo{" +
                "id_promo=" + id_promo +
                ", promo_name='" + promo_name + '\'' +
                ", start_date='Promo " + start_date + '\'' +
                ", end_date='" + end_date + '\'' +
                ", discount_pct=" + discount_pct +
                '}';
    }
}

