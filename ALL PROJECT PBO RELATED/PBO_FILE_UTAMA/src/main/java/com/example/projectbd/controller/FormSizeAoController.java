package com.example.projectbd.controller;

import com.example.projectbd.beans.SizeAo;
import com.example.projectbd.DAO.SizeAoDao;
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

public class FormSizeAoController {
    @FXML
    private Pane formSizeAo;
    @FXML
    private TextField txtSize;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnCancel;
    private HashMap<String, String> parameters = new HashMap<>();
    private SizeAo sizeAo;

    @FXML
    public void saveSizeAo(ActionEvent event) {
        parameters = (HashMap<String, String>) formSizeAo.getScene().getWindow().getScene().getUserData();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);

        Connection con = null;

        try {
            con = ConnectionManager.getConnection();

            if (parameters.get("mode").equalsIgnoreCase("add")) {
                SizeAo sizeAoNew = new SizeAo();
                if(!txtSize.getText().isBlank()) {
                    String name = txtSize.getText();
                    sizeAoNew.setName(name);

                    SizeAoDao.addSize(con, sizeAoNew);
                    System.out.println(sizeAoNew);

                    alert.setHeaderText(null);
                    alert.setContentText("Data has been added!");
                    alert.showAndWait();

                    cancelSizeAo();
                } else {
                    alert.setTitle("Empty Field");
                    alert.setHeaderText(null);
                    alert.setContentText("Please enter data.");
                    alert.showAndWait();
                }
            } else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                if(!txtSize.getText().isBlank()) {
                    String[] params = {
                            txtSize.getText(),
                            String.valueOf(sizeAo.getId())
                    };
                    SizeAoDao.updateSize(con, params);

                    System.out.println(sizeAo);
                    alert.setHeaderText(null);
                    alert.setContentText("Data has been edited!");
                    alert.showAndWait();

                    cancelSizeAo();
                } else {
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
    public void cancelSizeAo() {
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

    public void setSizeAoName(SizeAo sizeAo) {
        this.sizeAo=sizeAo;
        if (sizeAo != null) {
            txtSize.setText(sizeAo.getName());
        }
    }
}
