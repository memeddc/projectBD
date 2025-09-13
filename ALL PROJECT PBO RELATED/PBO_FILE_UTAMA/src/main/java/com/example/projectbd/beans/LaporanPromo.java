package com.example.projectbd.beans;

public class LaporanPromo {
    private String promo_name;
    private String start_date;
    private String end_date;
    private int total_usage;

    public LaporanPromo() {
    }

    public LaporanPromo(String promo_name, String start_date, String end_date, int total_usage) {
        this.promo_name = promo_name;
        this.start_date = start_date;
        this.end_date = end_date;
        this.total_usage = total_usage;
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

    public int getTotal_usage() {
        return total_usage;
    }

    public void setTotal_usage(int total_usage) {
        this.total_usage = total_usage;
    }

    @Override
    public String toString() {
        return "LaporanPromo{" +
                "promo_name='" + promo_name + '\'' +
                ", start_date='" + start_date + '\'' +
                ", end_date='" + end_date + '\'' +
                ", total_usage=" + total_usage +
                '}';
    }
}
