package com.example.projectbd.controller;

import com.example.projectbd.beans.AddOns;
import com.example.projectbd.DAO.AddOnsDao;
import com.example.projectbd.utils.ConnectionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;

public class FormAddOnsController {
    @FXML
    private Pane formAddOns;
    @FXML
    private TextField txtName;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnCancel;
    private HashMap<String, String> parameters = new HashMap<>();
    private AddOns addOns;

    public void setAddOnsName(AddOns addOns) {
        this.addOns = addOns;
        if (addOns != null) {
            txtName.setText(addOns.getName());
        }
    }

    @FXML
    public void saveAddOns(ActionEvent event) {
        parameters = (HashMap<String, String>) formAddOns.getScene().getWindow().getScene().getUserData();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);

        Connection con = null;

        try {
            con = ConnectionManager.getConnection();

            if (parameters.get("mode").equalsIgnoreCase("add")) {
                AddOns addOnsNew = new AddOns();
                if(!txtName.getText().isBlank()){
                    String name = txtName.getText();
                    addOnsNew.setName(name);

                    AddOnsDao.add(con, addOnsNew);
                    System.out.println(addOnsNew);

                    alert.setHeaderText(null);
                    alert.setContentText("Data has been added!");
                    alert.showAndWait();
                    cancelAddOns();
                }else {
                    alert.setTitle("Empty Field");
                    alert.setHeaderText(null);
                    alert.setContentText("Please enter data.");
                    alert.showAndWait();
                }
            } else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                if(!txtName.getText().isBlank()) {
                    String[] params = {
                            txtName.getText(),
                            String.valueOf(addOns.getId())
                    };
                    AddOnsDao.update(con, params);
                    System.out.println(addOns);
                    alert.setHeaderText(null);
                    alert.setContentText("Data has been edited!");
                    alert.showAndWait();
                    cancelAddOns();
                }
                else{
                    alert.setTitle("Empty Field");
                    alert.setHeaderText(null);
                    alert.setContentText("Please enter data.");
                    alert.showAndWait();
                }
            } else {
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
    public void cancelAddOns() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataAddOns.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Add-Ons Data");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}

