package com.example.projectbd.beans;

public class KombinasiBev {
    private String bev;
    private String addOns;

    private int total;

    public KombinasiBev() {
    }

    public String getBev() {
        return bev;
    }

    public void setBev(String bev) {
        this.bev = bev;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public String getAddOns() {
        return addOns;
    }

    public void setAddOns(String addOns) {
        this.addOns = addOns;
    }

    @Override
    public String toString() {
        return "KombinasiBev{" +
                "bev='" + bev + '\'' +
                ", addOns='" + addOns + '\'' +
                ", total=" + total +
                '}';
    }
}
