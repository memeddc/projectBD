package com.example.projectbd.controller;

import com.example.projectbd.beans.Beverage;
import com.example.projectbd.DAO.BeverageDao;
import com.example.projectbd.DAO.CategoryDao;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;

public class FormBeverageController implements Initializable {
    @FXML
    private Pane formBeverage;
    @FXML
    private TextField txtName;
    @FXML
    private ComboBox cmbCategory;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnCancel;
    private HashMap<String, String> parameters = new HashMap<>();
    private Beverage beverage;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            ArrayList<String> tipe = CategoryDao.getAllName(con);
            cmbCategory.setItems(FXCollections.observableArrayList(tipe));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void setBeverage(Beverage beverage) {
        this.beverage = beverage;
        if (beverage != null) {
            txtName.setText(beverage.getName());
            cmbCategory.setValue(beverage.getCategory());
        }
    }

    @FXML
    public void saveBeverage(ActionEvent event) {
        parameters = (HashMap<String, String>) formBeverage.getScene().getWindow().getScene().getUserData();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);

        Connection con = null;

        try {
            con = ConnectionManager.getConnection();

            if (parameters.get("mode").equalsIgnoreCase("add")) {
                Beverage beverage = new Beverage();
                if(!txtName.getText().isBlank() && cmbCategory.getValue()!=null) {
                    String name = txtName.getText();
                    String category = (String) cmbCategory.getValue();
                    beverage.setName(name);
                    beverage.setCategory(category);

                    BeverageDao.add(con, beverage);
                    System.out.println(beverage);

                    alert.setHeaderText(null);
                    alert.setContentText("Data has been added!");
                    alert.showAndWait();

                    cancelBeverage();
                }else{
                    alert.setTitle("Empty Field");
                    alert.setHeaderText(null);
                    alert.setContentText("Please enter data.");
                    alert.showAndWait();
                }
            } else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                if (!txtName.getText().isBlank() && cmbCategory.getValue() != null) {
                    String[] params = {
                            txtName.getText(),
                            (String) cmbCategory.getValue(),
                            String.valueOf(beverage.getId())
                    };
                    BeverageDao.update(con, params);
                    System.out.println(beverage);
                    alert.setHeaderText(null);
                    alert.setContentText("Data has been edited!");
                    alert.showAndWait();
                    cancelBeverage();
                } else {
                    alert.setTitle("Empty Field");
                    alert.setHeaderText(null);
                    alert.setContentText("Please enter data.");
                    alert.showAndWait();
                }
            }else {
                alert.setHeaderText(null);
                alert.setContentText("No data has been added/edited.");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }

    }
    @FXML
    public void cancelBeverage() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataBeverage.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Beverage Data");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}

