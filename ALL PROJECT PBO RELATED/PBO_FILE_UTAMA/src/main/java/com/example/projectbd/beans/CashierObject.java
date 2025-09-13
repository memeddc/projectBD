package com.example.projectbd.beans;

public class CashierObject {
    private int id;
    private String name;

    public CashierObject() {
        // Konstruktor kosong
    }

    public CashierObject(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter dan setter untuk id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter dan setter untuk name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "CashierObject{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
