package com.example.projectbd.beans;

public class AddOns {
    private int id;
    private String name;

    public AddOns() {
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
        return "AddOns{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
