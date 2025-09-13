package com.example.projectbd.beans;

public class SizeObject {
    private int id;
    private String sizeName;

    public SizeObject() {
    }

    public SizeObject(int id, String sizeName) {
        this.id = id;
        this.sizeName = sizeName;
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
}