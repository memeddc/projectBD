package com.example.projectbd.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {
    @FXML
    private Button priceAO;

    @FXML
    private Button priceBev;

    @FXML
    private Button memberships;

    @FXML
    private Button btnCashier;

    @FXML
    private Button btnPromo;

    @FXML
    private Button btnOrder;

    @FXML
    private Button btnLogOut;


    @FXML
    public void priceAO(ActionEvent event) throws IOException {
        Stage stage = (Stage) priceAO.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/price-add-ons.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Price Add-Ons");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void priceBev(ActionEvent event) throws IOException {
        Stage stage = (Stage) priceBev.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/price-beverage.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Price Beverages");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void memberships(ActionEvent event) throws IOException {
        Stage stage = (Stage) memberships.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/data-membership.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Membership Data");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void cashier(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnCashier.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataCashier.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Cashier Data");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void promo(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnPromo.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataPromo.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Promo Data");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void makeOrder(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnOrder.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/orderONLY.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Make Order");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void goToMenuLaporan(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnOrder.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/MenuLaporan.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Report Menu");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void logOut(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnLogOut.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/LoginPage.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Login Page");
        stage.setScene(scene);
        stage.show();
    }
}
