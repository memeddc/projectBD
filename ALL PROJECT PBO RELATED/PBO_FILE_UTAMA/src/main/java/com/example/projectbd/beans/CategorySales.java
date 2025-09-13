package com.example.projectbd.beans;

public class CategorySales {
    private String categoryName;
    private int jumlahPembelian;

    public CategorySales(String categoryName, int jumlahPembelian) {
        this.categoryName = categoryName;
        this.jumlahPembelian = jumlahPembelian;
    }

    public CategorySales() {
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getJumlahPembelian() {
        return jumlahPembelian;
    }

    public void setJumlahPembelian(int jumlahPembelian) {
        this.jumlahPembelian = jumlahPembelian;
    }

    @Override
    public String toString() {
        return "CategorySales{" +
                "categoryName='" + categoryName + '\'' +
                ", jumlahPembelian=" + jumlahPembelian +
                '}';
    }
}
