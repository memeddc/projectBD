package com.example.projectbd.controller;

import com.example.projectbd.beans.Category;
import com.example.projectbd.DAO.CategoryDao;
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

public class FormCategoryController {
    @FXML
    private Pane formCategory;
    @FXML
    private TextField txtCategory;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnCancel;
    private HashMap<String, String> parameters = new HashMap<>();
    private Category category;

    public void setCategory(Category category) {
        this.category = category;
        if (category != null) {
            txtCategory.setText(category.getCategory());
        }
    }

    @FXML
    public void saveCategory(ActionEvent event) {
        parameters = (HashMap<String, String>) formCategory.getScene().getWindow().getScene().getUserData();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);
        Dialog<String> dialog = new Dialog<>();

        Connection con = null;

        try {
            con = ConnectionManager.getConnection();

            if (parameters.get("mode").equalsIgnoreCase("add")) {
                Category category = new Category();
                if(!txtCategory.getText().isBlank()) {
                    String name = txtCategory.getText();
                    category.setCategory(name);

                    CategoryDao.add(con, category);
                    System.out.println(category);

                    alert.setHeaderText(null);
                    alert.setContentText("Data has been added!");
                    alert.showAndWait();
                    cancelCategory();
                }else {
                    alert.setTitle("Empty Field");
                    alert.setHeaderText(null);
                    alert.setContentText("Please enter data.");
                    alert.showAndWait();
                }
            } else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                if(!txtCategory.getText().isBlank()) {
                    String[] params = {
                            txtCategory.getText(),
                            String.valueOf(category.getId())
                    };
                    CategoryDao.update(con, params);
                    System.out.println(category);
                    alert.setHeaderText(null);
                    alert.setContentText("Data has been edited!.");
                    alert.showAndWait();
                    cancelCategory();
                }else {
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
    public void cancelCategory() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataCategory.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Beverage Category Data");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}

