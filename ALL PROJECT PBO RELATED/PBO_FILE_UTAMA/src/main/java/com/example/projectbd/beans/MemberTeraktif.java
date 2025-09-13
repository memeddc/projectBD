package com.example.projectbd.beans;

public class MemberTeraktif {
    private String nama;
    private int poin;

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getPoin() {
        return poin;
    }

    public void setPoin(int poin) {
        this.poin = poin;
    }

    public MemberTeraktif() {
    }

    @Override
    public String toString() {
        return "MemberTeraktif{" +
                "nama='" + nama + '\'' +
                ", poin='" + poin + '\'' +
                '}';
    }
}
