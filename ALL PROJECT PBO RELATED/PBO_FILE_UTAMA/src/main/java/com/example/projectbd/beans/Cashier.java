package com.example.projectbd.beans;

public class Cashier {
    private int id_cashier;
    private String name_cashier;
    private String username;
    private String password;
    private String confirmPassword;

    // Constructor
    public Cashier() {
    }

    public Cashier(int id_cashier, String name_cashier, String username, String password, String confirmPassword) {
        this.id_cashier = id_cashier;
        this.name_cashier = name_cashier;
        this.username = username;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    // PAM
    public int getId_cashier() {
        return id_cashier;
    }

    public void setId_cashier(int id_cashier) {
        this.id_cashier = id_cashier;
    }

    public String getName_cashier() {
        return name_cashier;
    }

    public void setName_cashier(String name_cashier) {
        this.name_cashier = name_cashier;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }


    // To String
    @Override
    public String toString() {
        return "Cashier{" +
                "id_cashier=" + id_cashier +
                ", name_cashier='" + name_cashier + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
