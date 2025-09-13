package com.example.projectbd.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuLaporanController {

    @FXML
    private Button btnLaporanBevTerlaris;

    @FXML
    private Button btnLaporanCashier;

    @FXML
    private Button btnLaporanHari;

    @FXML
    private Button exitButton;

    @FXML
    private Button btnLaporanKategori;

    @FXML
    private Button btnLaporanKombinasi;

    @FXML
    private Button btnLaporanMemberTeraktif;

    @FXML
    private Button btnLaporanPenjualan;

    @FXML
    private Button btnLaporanPromo;

    @FXML
    public void setBtnLaporanBevTerlaris(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanBevTerlaris.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LaporanBevTerlaris.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Beverage Report");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void setBalikExit(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanBevTerlaris.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/Main.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Main Menu");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void setBtnLaporanCashier(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanCashier.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LaporanCashier.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Cashier Report");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void setBtnLaporanHari(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanHari.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LaporanHariTerlaris.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Selling Day Report");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void setBtnLaporanKategori(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanKategori.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LaporanKategori.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Category Report");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void setBtnLaporanKombinasi(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanKombinasi.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LaporanKombinasiBev.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Beverage-AddOns Combination Report");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void setBtnLaporanMemberTeraktif(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanMemberTeraktif.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LaporanMemberTeraktif.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Membership Report");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void setBtnLaporanPenjualan(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanPenjualan.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LaporanPenjualan.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Sales Report");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void setBtnLaporanPromo(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLaporanPromo.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LaporanPromo.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Promo Report");
        stage.setScene(scene);
        stage.show();
    }
}

