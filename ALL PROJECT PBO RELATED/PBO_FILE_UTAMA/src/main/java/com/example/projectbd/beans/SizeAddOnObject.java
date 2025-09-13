package com.example.projectbd.beans;

public class SizeAddOnObject {
    private int id;
    private String sizeName;

    public SizeAddOnObject(int id, String sizeName) {
        this.id = id;
        this.sizeName = sizeName;
    }

    public SizeAddOnObject() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSizeName() {
        return sizeName;
    }

    public void setSizeName(String sizeName) {
        this.sizeName = sizeName;
    }

    @Override
    public String toString() {
        return sizeName;
    }
}
