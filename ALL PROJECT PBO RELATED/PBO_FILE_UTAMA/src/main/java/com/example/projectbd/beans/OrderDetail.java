package com.example.projectbd.beans;

public class OrderDetail {
    private String beverageName;
    private String size;
    private String addOns;

    public OrderDetail(String beverageName, String size, String addOns) {
        this.beverageName = beverageName;
        this.size = size;
        this.addOns = addOns;
    }

    public String getBeverageName() {
        return beverageName;
    }

    public void setBeverageName(String beverageName) {
        this.beverageName = beverageName;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getAddOns() {
        return addOns;
    }

    public void setAddOns(String addOns) {
        this.addOns = addOns;
    }
}

