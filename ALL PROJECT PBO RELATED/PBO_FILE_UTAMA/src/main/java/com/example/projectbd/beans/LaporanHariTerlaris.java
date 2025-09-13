package com.example.projectbd.beans;

public class LaporanHariTerlaris {
    private String day;
    private int average_sales;

    public LaporanHariTerlaris() {
    }

    public LaporanHariTerlaris(String day, int avg_sales) {
        this.day = day;
        this.average_sales = avg_sales;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public int getAverage_sales() {
        return average_sales;
    }

    public void setAverage_sales(int average_sales) {
        this.average_sales = average_sales;
    }

    @Override
    public String toString() {
        return "LaporanHariTerlaris{" +
                "day='" + day + '\'' +
                ", avg_sales=" + average_sales +
                '}';
    }
}
