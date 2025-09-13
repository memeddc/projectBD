package com.example.projectbd.controller;

import com.example.projectbd.beans.Cashier;
import com.example.projectbd.DAO.CashierDao;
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
import java.time.LocalDate;
import java.util.HashMap;

public class FormCashierController {
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtUsername;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private PasswordField txtConfirmPass;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnCancel;
    @FXML
    private Pane frmPane;
    private Cashier cashier;
    private String fxmlTarget;
    private CashierController cashierController;
    private HashMap<String, String> parameters = new HashMap<>();

    public void setCashierController(CashierController cashierController) {
        this.cashierController = cashierController;
    }

    public void setCashier(Cashier cashier) {
        this.cashier = cashier;
        txtName.setText(cashier.getName_cashier());
        txtUsername.setText(cashier.getUsername());
        txtPassword.setText(cashier.getPassword());
    }

    public void setFxmlTarget(String fxmlTarget) {
        this.fxmlTarget = fxmlTarget;
    }

    public void setParameters(HashMap<String, String> parameters) {
        this.parameters = parameters;
    }

    @FXML
    public void save(ActionEvent event) {
        parameters = (HashMap<String, String>) frmPane.getScene().getUserData();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Dialog<String> dialog = new Dialog<>();
        boolean showDialog = true;
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();

            if (parameters.get("mode").equalsIgnoreCase("add")) {
                if (!txtName.getText().isBlank() && !txtUsername.getText().isBlank()) {
                    Cashier cashier = new Cashier();
                    cashier.setName_cashier(txtName.getText());
                    cashier.setUsername(txtUsername.getText());
                    cashier.setPassword(txtPassword.getText());
                    cashier.setConfirmPassword(txtConfirmPass.getText());
                    if (cashier.getConfirmPassword().equals(cashier.getPassword())) {       // Check password & confirm password
                        CashierDao.save(con, cashier);
                        System.out.println(cashier);
                        dialog.setContentText("Data has been added!");
                    } else {
                        showDialog = false;
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Edit Error");
                        alert.setHeaderText(null);
                        alert.setContentText("Please reconfirm your password.");
                        alert.showAndWait();
                        txtPassword.clear();
                        txtConfirmPass.clear();
                    }
                }
                else {
                    showDialog = false;
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Edit Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Please fill in all the fields.");
                    alert.showAndWait();
                    txtPassword.clear();
                    txtConfirmPass.clear();
                }
            }
            else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                String[] params = new String[5];
                params[0] = txtName.getText();
                params[1] = txtUsername.getText();
                params[2] = txtPassword.getText();
                params[3] = txtConfirmPass.getText();
                params[4] = String.valueOf(cashier.getId_cashier());
                if (params[2].equals(params[3])) {                              // Check password & confirm password
                    CashierDao.update(con, params);
                    dialog.setContentText("Data has been edited!");
                }
                else {
                    showDialog = false;
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Edit Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Please reconfirm your password.");
                    alert.showAndWait();
                    txtPassword.clear();
                    txtConfirmPass.clear();
                }
            }
            else {
                dialog.setContentText("Data has been saved!");
            }

            if (showDialog) {
                Stage stage = (Stage) btnSave.getScene().getWindow();
                try {
                    Parent root = FXMLLoader.load(getClass().getResource(fxmlTarget));
                    Scene scene = new Scene(root);
                    if (fxmlTarget.equalsIgnoreCase("/com/example/projectbd/fxml/LoginPage.fxml")) {
                        stage.setTitle("Login Page");
                    } else if (fxmlTarget.equalsIgnoreCase("/com/example/projectbd/fxml/DataCashier.fxml")) {
                        stage.setTitle("Cashier Data");
                    }
                    stage.setScene(scene);
                    stage.show();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }
        if (showDialog) {
            dialog.getDialogPane().getButtonTypes().add(okButtonType);
            dialog.showAndWait();
        }
    }

    @FXML
    public void cancel() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlTarget));
            Scene scene = new Scene(root);
            if (fxmlTarget.equalsIgnoreCase("/com/example/projectbd/fxml/LoginPage.fxml")) {
                stage.setTitle("Login Page");
            } else if (fxmlTarget.equalsIgnoreCase("/com/example/projectbd/fxml/DataCashier.fxml")) {
                stage.setTitle("Cashier Data");
            }
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

