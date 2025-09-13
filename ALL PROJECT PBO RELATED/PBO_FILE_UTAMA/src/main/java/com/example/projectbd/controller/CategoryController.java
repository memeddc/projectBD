package com.example.projectbd.controller;

import com.example.projectbd.beans.AddOns;
import com.example.projectbd.beans.Category;
import com.example.projectbd.DAO.CategoryDao;
import com.example.projectbd.utils.ConnectionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.ResourceBundle;

public class CategoryController implements Initializable {
    @FXML
    private Button btnBack;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnEdit;
    @FXML
    private TableView<Category> tblCategory;
    @FXML
    private ObservableList<Category> listCategory;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // TABEL CATEGORY
        System.out.println("initialize function");
        listCategory = FXCollections.emptyObservableList();
        //kosongkan tabel
        tblCategory.getColumns().clear();
        //inisialisasi kolom
        TableColumn idCol = new TableColumn("No");
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<AddOns, Integer>("id"));

        TableColumn categoryCol = new TableColumn("Category");
        categoryCol.setMinWidth(100);
        categoryCol.setCellValueFactory(new PropertyValueFactory<AddOns, String>("category"));

        tblCategory.getColumns().addAll(idCol, categoryCol);

        //Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listCategory = FXCollections.observableList(CategoryDao.getAll(con));
            for (Category c : listCategory) {
                System.out.println(c);
            }
            tblCategory.setItems(listCategory);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }


    @FXML
    public void editData(ActionEvent event) throws IOException {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            Stage stage = (Stage) btnEdit.getScene().getWindow();
            Category category = tblCategory.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (category != null) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/FormCategory.fxml"));
                Parent root = loader.load();

                FormCategoryController controller = loader.getController();
                int id = category.getId();
                controller.setCategory(CategoryDao.get(con, id));

                HashMap<String, String> data = new HashMap<>();
                data.put("mode", "edit");
                Scene scene = new Scene(root);
                scene.setUserData(data);
                stage.setTitle("Category Form");
                stage.setScene(scene);
                stage.show();

                tblCategory.refresh();
            } else {
                alert.setHeaderText(null);
                alert.setContentText("No item has been selected to edit.");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void add(ActionEvent event) {
        Stage stage = (Stage) btnAdd.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(this.getClass().getResource("/com/example/projectbd/fxml/FormCategory.fxml"));
            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Category Form");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }


    @FXML
    public void deleteData(ActionEvent event) {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            Category category = tblCategory.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (category != null) {
                CategoryDao.deleteCategory(con, category);
                System.out.println(category);
                listCategory = FXCollections.observableList(CategoryDao.getAll(con));
                for (Category c : listCategory) {
                    System.out.println(c);
                }
                tblCategory.setItems(listCategory);
            } else {
                alert.setHeaderText(null);
                alert.setContentText("No item has been selected to edit.");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    public void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataBeverage.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Beverage Data");
        stage.setScene(scene);
        stage.show();
    }


}
