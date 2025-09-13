package com.example.projectbd.controller;

import com.example.projectbd.DAO.DataPriceAddOnsDao;
import com.example.projectbd.DAO.DataPriceBeverageDao;
import com.example.projectbd.beans.PriceBeverage;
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

public class DataPriceBeverageController implements Initializable {
    @FXML
    private Button btnEdit;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnDelete;

    @FXML
    private TableView tableBeverage;

    @FXML
    private Button btnBack;

    @FXML
    private ObservableList<PriceBeverage> listPriceBeverage;

    @FXML
    private Button btnDataBeverage;

    private PriceBeverage priceBeverage;

    public DataPriceBeverageController() {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("initialize function");
        listPriceBeverage = FXCollections.observableArrayList();
        //kosongkan tabel
        tableBeverage.getColumns().clear();

        //inisialisasi kolom
        TableColumn<PriceBeverage, Integer> idCol = new TableColumn<>("ID");
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<PriceBeverage, String> bevCol = new TableColumn<>("Beverage");
        bevCol.setMinWidth(100);
        bevCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<PriceBeverage, String> catCol = new TableColumn<>("Categories");
        catCol.setMinWidth(100);
        catCol.setCellValueFactory(new PropertyValueFactory<>("category"));

        TableColumn<PriceBeverage, String> sizeCol = new TableColumn<>("Size");
        sizeCol.setMinWidth(100);
        sizeCol.setCellValueFactory(new PropertyValueFactory<>("size"));

        TableColumn<PriceBeverage, Double> priceCol = new TableColumn<>("Price");
        priceCol.setMinWidth(100);
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        tableBeverage.getColumns().addAll(idCol, bevCol, catCol, sizeCol, priceCol);

        //Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listPriceBeverage = FXCollections.observableList(DataPriceBeverageDao.getAll(con));

            for (PriceBeverage pb : listPriceBeverage) {
                System.out.println(pb);
            }

            tableBeverage.setItems(listPriceBeverage);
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
            Parent root = FXMLLoader.load(this.getClass().getResource("/com/example/projectbd/fxml/add-priceBeverage.fxml"));
            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Price Beverage Form");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void edit() throws IOException {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            Stage stage = (Stage) btnEdit.getScene().getWindow();
            PriceBeverage priceBeverage = (PriceBeverage) tableBeverage.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (priceBeverage != null) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/edit-priceBeverage.fxml"));
                Parent root = loader.load();

                EditPriceBeverageController controller = loader.getController();
                int id = priceBeverage.getId();
                controller.setBeverage(DataPriceBeverageDao.get(con, id));
                controller.setBeverage(priceBeverage);

                HashMap<String, String> data = new HashMap<>();
                data.put("mode", "edit");
                Scene scene = new Scene(root);
                scene.setUserData(data);
                stage.setTitle("Price Beverage Form");
                stage.setScene(scene);
                stage.show();

                tableBeverage.refresh();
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
            PriceBeverage priceBeverage = (PriceBeverage) tableBeverage.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (priceBeverage != null) {
                DataPriceBeverageDao.delete(con, priceBeverage);
                System.out.println(priceBeverage);
                listPriceBeverage = FXCollections.observableList(DataPriceBeverageDao.getAll(con));
                for (PriceBeverage pb1 : listPriceBeverage) {
                    System.out.println(pb1);
                }
                tableBeverage.setItems(listPriceBeverage);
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
    public void goBeverage(ActionEvent event) throws IOException {
        Stage stage = (Stage)  btnDataBeverage.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataBeverage.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Beverage Data");
        stage.setScene(scene);
        stage.show();
    }
}
