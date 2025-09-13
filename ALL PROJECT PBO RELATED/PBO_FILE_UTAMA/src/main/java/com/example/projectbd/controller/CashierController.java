package com.example.projectbd.controller;

import com.example.projectbd.beans.Cashier;
import com.example.projectbd.DAO.CashierDao;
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

public class CashierController implements Initializable {
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnBack;
    @FXML
    private TableView<Cashier> tblCashier;
    @FXML
    private TableColumn<Cashier, Integer> idCol;
    @FXML
    private TableColumn<Cashier, String> nameCol;
    @FXML
    private ObservableList<Cashier> listCashier;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initialize function");
        listCashier = FXCollections.emptyObservableList();

        //inisialisasi kolom
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<>("id_cashier"));

        nameCol.setMinWidth(100);
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name_cashier"));

        listCashier = FXCollections.observableArrayList();
        //Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listCashier.setAll(CashierDao.getAll(con));
            for (Cashier cashier : listCashier) {
                System.out.println(cashier);
            }
            tblCashier.setItems(listCashier);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    @FXML
    public void create() {
        Stage stage = (Stage) btnAdd.getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(this.getClass().getResource("/com/example/projectbd/fxml/FormCashier.fxml"));
            Parent root = loader.load();
            FormCashierController controller = loader.getController();
            controller.setCashierController(this);
            controller.setFxmlTarget("/com/example/projectbd/fxml/DataCashier.fxml");

            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Cashier Form");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void edit() {
        Cashier selected = tblCashier.getSelectionModel().getSelectedItem();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);
        if (selected != null) {
            Stage stage = (Stage) btnEdit.getScene().getWindow();
            try {
                FXMLLoader loader = new FXMLLoader(this.getClass().getResource("/com/example/projectbd/fxml/FormCashier.fxml"));
                Parent root = loader.load();
                FormCashierController controller = loader.getController();
                controller.setCashier(selected);
                controller.setFxmlTarget("/com/example/projectbd/fxml/DataCashier.fxml");

                Scene scene = new Scene(root);
                HashMap<String, String> data = new HashMap<>();
                data.put("mode", "edit");
                scene.setUserData(data);
                stage.setTitle("Cashier Form");
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        else {
                alert.setHeaderText(null);
                alert.setContentText("No item has been selected to edit.");
                alert.showAndWait();
            }
    }

    @FXML
    public void delete() {
        Cashier selected = tblCashier.getSelectionModel().getSelectedItem();
        Connection con = null;
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);
        try {
            con = ConnectionManager.getConnection();
            if (selected != null) {
                CashierDao.delete(selected);
                tblCashier.getItems().remove(selected);
            } else {
                alert.setHeaderText(null);
                alert.setContentText("No item has been selected to delete.");
                alert.showAndWait();
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    @FXML
    public void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/Main.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Main Menu");
        stage.setScene(scene);
        stage.show();
    }
}

