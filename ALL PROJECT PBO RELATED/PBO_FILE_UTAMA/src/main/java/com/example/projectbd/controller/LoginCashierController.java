package com.example.projectbd.controller;

import com.example.projectbd.beans.Promo;
import com.example.projectbd.DAO.CashierDao;
import com.example.projectbd.DAO.PromoDao;
import com.example.projectbd.utils.ConnectionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;

public class LoginCashierController {
    @FXML
    private TextField txtUsername;
    @FXML
    private PasswordField txtPassword;
    @FXML
    private Button btnLogin;
    @FXML
    private Button btnSignUp;

    @FXML
    public void login(ActionEvent event) {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            if (txtUsername.getText().isEmpty() || txtPassword.getText().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Login Error");
                alert.setHeaderText(null);
                alert.setContentText("Please fill in the username and password.");
                alert.showAndWait();
            }
            else if (CashierDao.confirmLogin(con, txtUsername.getText(), txtPassword.getText())) {
                Stage stage = (Stage) btnLogin.getScene().getWindow();
                try {
                    Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/Main.fxml"));
                    Scene scene = new Scene(root);
                    stage.setTitle("Main Menu");
                    stage.setScene(scene);
                    stage.show();
                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }
            else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Login Error");
                alert.setHeaderText(null);
                alert.setContentText("Invalid username or password.");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void signUp(ActionEvent event) {
        Stage stage = (Stage) btnSignUp.getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/FormCashier.fxml"));
            Parent root = loader.load();
            FormCashierController controller = loader.getController();
            controller.setFxmlTarget("/com/example/projectbd/fxml/LoginPage.fxml");

            HashMap<String, String> parameters = new HashMap<>();
            parameters.put("mode", "add");
            controller.setParameters(parameters);

            Scene scene = new Scene(root);
            scene.setUserData(parameters);
            stage.setTitle("Sign Up");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

