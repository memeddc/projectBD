package com.example.projectbd.controller;

import com.example.projectbd.DAO.DataPriceAddOnsDao;
import com.example.projectbd.beans.PriceAO;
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

public class FormAddPriceAddOnsController implements Initializable {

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
    private Pane formAddAO;

    private PriceAO priceAO;

    private HashMap<String, String> parameters = new HashMap<>();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try (Connection con = ConnectionManager.getConnection()) {
            // Initialize Add-Ons ComboBox
            ArrayList<String> tipeAo = DataPriceAddOnsDao.getAllName(con);
            Set<String> uniqueAddOns = new HashSet<>(tipeAo);
            cboxName.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueAddOns)));

            // Initialize Size ComboBox
            ArrayList<String> allSizes = DataPriceAddOnsDao.getAllSizes(con);
            Set<String> uniqueSizes = new HashSet<>(allSizes);
            cboxSize.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueSizes)));

            // Listener untuk Add-Ons ComboBox
            cboxName.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    try (Connection con2 = ConnectionManager.getConnection()) {
                        ArrayList<String> allAvailableSizes = DataPriceAddOnsDao.getAllSizes(con2);
                        ArrayList<String> addOnSizes = DataPriceAddOnsDao.getSizesByAddOn(con2, newValue);
                        allAvailableSizes.removeAll(addOnSizes);
                        cboxSize.setItems(FXCollections.observableArrayList(new ArrayList<>(new HashSet<>(allAvailableSizes))));
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            });

            // Listener untuk Size ComboBox
            cboxSize.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    try (Connection con2 = ConnectionManager.getConnection()) {
                        ArrayList<String> allAvailableAddOns = DataPriceAddOnsDao.getAllName(con2);
                        ArrayList<String> addOnsBySize = DataPriceAddOnsDao.getAddOnsBySize(con2, newValue);
                        allAvailableAddOns.removeAll(addOnsBySize);
                        cboxName.setItems(FXCollections.observableArrayList(new ArrayList<>(new HashSet<>(allAvailableAddOns))));
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                }
            });

        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to initialize data from database.");
            e.printStackTrace();
        }
    }

    @FXML
    public void save(ActionEvent event) {
        parameters = (HashMap<String, String>) formAddAO.getScene().getWindow().getScene().getUserData();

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
                PriceAO priceAO = new PriceAO();
                String nameAO = cboxName.getValue();
                String sizeAO = cboxSize.getValue();
                priceAO.setPrice(price);
                priceAO.setName(nameAO);
                priceAO.setSize(sizeAO);
                String[] params = {
                        txtPrice.getText(),
                        cboxName.getValue(),
                        cboxSize.getValue()
                };

                DataPriceAddOnsDao.add(con, params);
                System.out.println(priceAO);

                showAlert(Alert.AlertType.INFORMATION, "Success", "Data has been added!");
                cancelAddOns();
            } else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                String[] params = {
                        txtPrice.getText(),
                        String.valueOf(priceAO.getId())
                };
                DataPriceAddOnsDao.update(con, params);
                System.out.println(priceAO);

                showAlert(Alert.AlertType.INFORMATION, "Success", "Data has been edited!");
                cancelAddOns();
            } else {
                showAlert(Alert.AlertType.INFORMATION, "Information", "No data has been added/edited.");
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to save data to database.");
            e.printStackTrace();
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    @FXML
    public void cancelAddOns() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/price-add-ons.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Price Add-Ons");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Navigation Error", "Failed to load the Price Add-Ons page.");
            e.printStackTrace();
        }
    }

    public void setAddOns(PriceAO priceAO) {
        this.priceAO = priceAO;
        if (priceAO != null) {
            txtPrice.setText(String.valueOf(priceAO.getPrice()));
            cboxName.setValue(priceAO.getName());
            cboxSize.setValue(priceAO.getSize());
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