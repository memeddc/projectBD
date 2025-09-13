package com.example.projectbd.controller;

import com.example.projectbd.DAO.DataMembershipDao;
import com.example.projectbd.beans.Membership;
import com.example.projectbd.utils.ConnectionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;

public class FormAddMembershipController {

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnSave;

    @FXML
    private AnchorPane formAddMember;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtTelp;

    private Membership membership;

    private HashMap<String, String> parameters = new HashMap<>();

    @FXML
    public void save(ActionEvent event) {
        parameters = (HashMap<String, String>) formAddMember.getScene().getWindow().getScene().getUserData();

        Connection con = null;

        try {
            con = ConnectionManager.getConnection();

            if (txtName.getText().isEmpty() || txtTelp.getText().isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "All fields must be filled out before saving.");
                return;
            }

            if (parameters.get("mode").equalsIgnoreCase("add")) {
                Membership membership = new Membership();
                String name = txtName.getText();
                String notelp = txtTelp.getText();
                membership.setName(name);
                membership.setNoTelp(notelp);
                String[] params = {
                        txtName.getText(),
                        txtTelp.getText()
                };

                DataMembershipDao.add(con, params);
                System.out.println(membership);

                showAlert(Alert.AlertType.INFORMATION, "Success", "Data has been added!");
                cancelMember();
            } else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                String[] params = {
                        txtName.getText(),
                        txtTelp.getText(),
                        String.valueOf(membership.getId())
                };
                DataMembershipDao.update(con, params);
                System.out.println(membership);

                showAlert(Alert.AlertType.INFORMATION, "Success", "Data has been edited!");
                cancelMember();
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
    public void cancelMember() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/data-membership.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Membership Data");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Navigation Error", "Failed to load the Data Membership page.");
            e.printStackTrace();
        }
    }

    public void setMember(Membership membership) {
        this.membership = membership;
        if (membership != null) {
            txtName.setText(String.valueOf(membership.getName()));
            txtTelp.setText(String.valueOf(membership.getNoTelp()));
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