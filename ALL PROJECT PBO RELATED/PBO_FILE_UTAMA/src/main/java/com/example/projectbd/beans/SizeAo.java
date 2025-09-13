package com.example.projectbd.beans;

public class SizeAo {
    private int id;
    private String name;

    public SizeAo() {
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
        return "SizeAo{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
