package com.example.projectbd.controller;

import com.example.projectbd.DAO.DataPriceBeverageDao;
import com.example.projectbd.beans.PriceBeverage;
import com.example.projectbd.utils.ConnectionManager;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;

public class EditPriceBeverageController implements Initializable {

    @FXML
    private ComboBox<String> cboxName;

    @FXML
    private ComboBox<String> cboxSize;

    @FXML
    private TextField txtPrice;

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnSave;

    @FXML
    private Pane formAddBeverage;

    private PriceBeverage priceBeverage;

    private HashMap<String, String> parameters = new HashMap<>();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Connection con;
        try {
            con = ConnectionManager.getConnection();

            // Inisialisasi Add-Ons ComboBox
            ArrayList<String> tipePb = DataPriceBeverageDao.getAllName(con);
            Set<String> uniqueBeverage = new HashSet<>(tipePb);
            cboxName.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueBeverage)));

            // Inisialisasi Size ComboBox
            ArrayList<String> sizePb = DataPriceBeverageDao.getAllSize(con);
            Set<String> uniqueSizes = new HashSet<>(sizePb);
            cboxSize.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueSizes)));

            // Listener untuk ComboBox Add-Ons
            cboxName.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    try {
                        ArrayList<String> availableSizes = DataPriceBeverageDao.getSizesByBeverage(con, newValue);
                        Set<String> uniqueAvailableSizes = new HashSet<>(availableSizes);
                        cboxSize.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueAvailableSizes)));
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            });

            // Listener untuk ComboBox Size
            cboxSize.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    try {
                        ArrayList<String> availableBeverage = DataPriceBeverageDao.getBeveragesBySize(con, newValue);
                        Set<String> uniqueAvailableBeverage = new HashSet<>(availableBeverage);
                        cboxName.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueAvailableBeverage)));
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            });

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void save(ActionEvent event) {
        parameters = (HashMap<String, String>) formAddBeverage.getScene().getWindow().getScene().getUserData();

        Connection con = null;

        try {
            con = ConnectionManager.getConnection();

            if (txtPrice.getText().isEmpty() || cboxName.getValue() == null || cboxSize.getValue() == null) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "All fields must be filled out before saving.");
                return;
            }

            int price;
            try {
                price = Integer.parseInt(txtPrice.getText());
            } catch (NumberFormatException e) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Price must be a valid number.");
                return;
            }

            if (parameters.get("mode").equalsIgnoreCase("add")) {
                PriceBeverage priceBeverage = new PriceBeverage();
                String nameBeverage = cboxName.getValue();
                String sizeBeverage = cboxSize.getValue();
                priceBeverage.setPrice(price);
                priceBeverage.setName(nameBeverage);
                priceBeverage.setSize(sizeBeverage);
                String[] params = {
                        txtPrice.getText(),
                        cboxName.getValue(),
                        cboxSize.getValue()
                };

                DataPriceBeverageDao.add(con, params);
                System.out.println(priceBeverage);

                showAlert(Alert.AlertType.INFORMATION, "Success", "Data has been added!");
                cancelBev();
            } else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                String[] params = {
                        txtPrice.getText(),
                        String.valueOf(priceBeverage.getId())
                };
                DataPriceBeverageDao.update(con, params);
                System.out.println(priceBeverage);

                showAlert(Alert.AlertType.INFORMATION, "Success", "Data has been edited!");
                cancelBev();
            } else {
                showAlert(Alert.AlertType.INFORMATION, "Information", "No data has been added/edited.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to save data to the database.");
            e.printStackTrace();
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    @FXML
    public void cancelBev() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/price-beverage.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Price Beverage");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void setBeverage(PriceBeverage priceBeverage) {
        this.priceBeverage = priceBeverage;
        if (priceBeverage != null) {
            txtPrice.setText(String.valueOf(priceBeverage.getPrice()));
            cboxName.setValue(priceBeverage.getName());
            cboxSize.setValue(priceBeverage.getSize());
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}

