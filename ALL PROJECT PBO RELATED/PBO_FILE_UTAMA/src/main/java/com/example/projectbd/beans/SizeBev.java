package com.example.projectbd.beans;

public class SizeBev {
    private int id;
    private String name;

    public SizeBev() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "SizeBev{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
