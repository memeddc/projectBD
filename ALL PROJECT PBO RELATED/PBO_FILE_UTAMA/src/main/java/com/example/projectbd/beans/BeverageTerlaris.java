package com.example.projectbd.beans;

public class BeverageTerlaris {
    private String nama;
    private int jumlah;

    public BeverageTerlaris() {
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    @Override
    public String toString() {
        return "DataPenjualan{" +
                "nama='" + nama + '\'' +
                ", jumlah=" + jumlah +
                '}';
    }
}
