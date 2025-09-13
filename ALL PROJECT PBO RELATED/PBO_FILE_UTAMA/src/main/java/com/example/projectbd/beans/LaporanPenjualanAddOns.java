package com.example.projectbd.beans;

public class LaporanPenjualanAddOns {
    private String name;
    private int qty;
    private int totalPrice;

    public LaporanPenjualanAddOns() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }


    public int getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(int totalPrice) {
        this.totalPrice = totalPrice;
    }

    @Override
        public String toString() {
            return "LaporanPromo{" +
                    "promo_name='" + name + '\'' +
                    ", start_date='" + qty + '\'' +
                    ", total_usage=" + totalPrice +
                    '}';
    }
}
