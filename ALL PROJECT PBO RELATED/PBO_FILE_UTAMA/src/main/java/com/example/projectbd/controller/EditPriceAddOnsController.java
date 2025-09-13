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

public class EditPriceAddOnsController implements Initializable {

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
        Connection con;
        try {
            con = ConnectionManager.getConnection();

            // Inisialisasi Add-Ons ComboBox
            ArrayList<String> tipeAo = DataPriceAddOnsDao.getAllName(con);
            Set<String> uniqueAddOns = new HashSet<>(tipeAo);
            cboxName.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueAddOns)));

            // Inisialisasi Size ComboBox
            ArrayList<String> sizeAo = DataPriceAddOnsDao.getAllSizes(con);
            Set<String> uniqueSizes = new HashSet<>(sizeAo);
            cboxSize.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueSizes)));

            // Listener untuk ComboBox Add-Ons
            cboxName.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    ArrayList<String> availableSizes = DataPriceAddOnsDao.getSizesByAddOn(con, newValue);
                    Set<String> uniqueAvailableSizes = new HashSet<>(availableSizes);
                    cboxSize.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueAvailableSizes)));
                }
            });

            // Listener untuk ComboBox Size
            cboxSize.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
                if (newValue != null) {
                    try {
                        ArrayList<String> availableAddOns = DataPriceAddOnsDao.getAddOnsBySize(con, newValue);
                        Set<String> uniqueAvailableAddOns = new HashSet<>(availableAddOns);
                        cboxName.setItems(FXCollections.observableArrayList(new ArrayList<>(uniqueAvailableAddOns)));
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
            System.out.println(e.getMessage());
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
