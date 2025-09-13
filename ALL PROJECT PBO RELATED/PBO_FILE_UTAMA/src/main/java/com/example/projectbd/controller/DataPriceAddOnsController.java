package com.example.projectbd.controller;

import com.example.projectbd.DAO.DataPriceAddOnsDao;
import com.example.projectbd.beans.PriceAO;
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

public class DataPriceAddOnsController implements Initializable {
    @FXML
    private Button btnEdit;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnDelete;

    @FXML
    private TableView tableAddOns;

    @FXML
    private Button btnBack;

    @FXML
    private ObservableList<PriceAO> listPriceAddOns;

    @FXML
    private Button btnDataAddOns;

    private PriceAO priceAO;

    public DataPriceAddOnsController() {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("initialize function");
        listPriceAddOns = FXCollections.observableArrayList();
        //kosongkan tabel
        tableAddOns.getColumns().clear();

        //inisialisasi kolom
        TableColumn<PriceAO, Integer> idCol = new TableColumn<>("ID");
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<PriceAO, String> addOnsCol = new TableColumn<>("Add-Ons Name");
        addOnsCol.setMinWidth(200);
        addOnsCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<PriceAO, String> sizeCol = new TableColumn<>("Size");
        sizeCol.setMinWidth(100);
        sizeCol.setCellValueFactory(new PropertyValueFactory<>("size"));

        TableColumn<PriceAO, Double> priceCol = new TableColumn<>("Price");
        priceCol.setMinWidth(100);
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        tableAddOns.getColumns().addAll(idCol, addOnsCol, sizeCol, priceCol);

        //Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listPriceAddOns = FXCollections.observableList(DataPriceAddOnsDao.getAll(con));

            for (PriceAO ao : listPriceAddOns) {
                System.out.println(ao);
            }

            tableAddOns.setItems(listPriceAddOns);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    @FXML
    public void add(ActionEvent event) {
        Stage stage = (Stage) btnAdd.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(this.getClass().getResource("/com/example/projectbd/fxml/add-priceAO.fxml"));
            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Price Add-Ons Form");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void edit() throws IOException{
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            Stage stage = (Stage) btnEdit.getScene().getWindow();
            PriceAO priceAO = (PriceAO) tableAddOns.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (priceAO != null) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/edit-priceAO.fxml"));
                Parent root = loader.load();

                EditPriceAddOnsController controller = loader.getController();
                int id = priceAO.getId();
                controller.setAddOns(DataPriceAddOnsDao.get(con, id));
                controller.setAddOns(priceAO);

                HashMap<String, String> data = new HashMap<>();
                data.put("mode", "edit");
                Scene scene = new Scene(root);
                scene.setUserData(data);
                stage.setTitle("Price Add-Ons Form");
                stage.setScene(scene);
                stage.show();

                tableAddOns.refresh();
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
    public void deleteData(ActionEvent event) {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            PriceAO priceAO = (PriceAO) tableAddOns.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (priceAO != null) {
                DataPriceAddOnsDao.delete(con, priceAO);
                System.out.println(priceAO);
                listPriceAddOns = FXCollections.observableList(DataPriceAddOnsDao.getAll(con));
                for (PriceAO priceAO1 : listPriceAddOns) {
                    System.out.println(priceAO1);
                }
                tableAddOns.setItems(listPriceAddOns);
            } else {
                alert.setHeaderText(null);
                alert.setContentText("No item has been selected to delete.");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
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

    @FXML
    public void goAddOns(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnDataAddOns.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataAddOns.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Add-Ons Data");
        stage.setScene(scene);
        stage.show();
    }
}