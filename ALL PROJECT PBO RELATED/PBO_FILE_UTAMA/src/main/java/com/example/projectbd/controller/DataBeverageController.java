package com.example.projectbd.controller;

import com.example.projectbd.beans.Beverage;
import com.example.projectbd.beans.SizeBev;
import com.example.projectbd.DAO.BeverageDao;
import com.example.projectbd.DAO.SizeBevDao;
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

public class DataBeverageController implements Initializable {
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnBack;
    @FXML
    private Button btnCategory;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnAddSize;
    @FXML
    private Button btnEditSize;
    @FXML
    private TableView<Beverage> tblBeverage;
    @FXML
    private ObservableList<Beverage> listBeverage;
    @FXML
    private TableView<SizeBev> tblSizeBev;
    @FXML
    private ObservableList<SizeBev> listSizeBev;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // TABEL ADD ONS
        System.out.println("initialize function");
        listBeverage = FXCollections.emptyObservableList();

        //kosongkan tabel
        tblBeverage.getColumns().clear();
        //inisialisasi kolom
        TableColumn idCol = new TableColumn("No");
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<Beverage, Integer>("id"));

        TableColumn bevCol = new TableColumn("Beverage Name");
        bevCol.setMinWidth(100);
        bevCol.setCellValueFactory(new PropertyValueFactory<Beverage, String>("name"));

        TableColumn categoryCol = new TableColumn("Category");
        categoryCol.setMinWidth(100);
        categoryCol.setCellValueFactory(new PropertyValueFactory<Beverage, String>("category"));

        tblBeverage.getColumns().addAll(idCol, bevCol, categoryCol);

        // TABEL SIZE AO
        listSizeBev = FXCollections.emptyObservableList();

        //kosongkan tabel
        tblSizeBev.getColumns().clear();
        //inisialisasi kolom
        TableColumn idsizeBevCol = new TableColumn("No");
        idsizeBevCol.setMinWidth(50);
        idsizeBevCol.setCellValueFactory(new PropertyValueFactory<Beverage, Integer>("id"));

        TableColumn sizeBevCol = new TableColumn("Beverage Size");
        sizeBevCol.setMinWidth(100);
        sizeBevCol.setCellValueFactory(new PropertyValueFactory<Beverage, String>("name"));

        tblSizeBev.getColumns().addAll(idsizeBevCol, sizeBevCol);

        //Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listBeverage = FXCollections.observableList(BeverageDao.getAll(con));
            for (Beverage bev : listBeverage) {
                System.out.println(bev);
            }
            tblBeverage.setItems(listBeverage);

            listSizeBev = FXCollections.observableList(SizeBevDao.getAllSize(con));
            for (SizeBev sb : listSizeBev) {
                System.out.println(sb);
            }
            tblSizeBev.setItems(listSizeBev);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    //TABEL BEV
    @FXML
    public void editData(ActionEvent event) throws IOException {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            Stage stage = (Stage) btnEdit.getScene().getWindow();
            Beverage beverage = tblBeverage.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (beverage != null) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/FormBeverage.fxml"));
                Parent root = loader.load();


                FormBeverageController controller = loader.getController();
                int id = beverage.getId();
                controller.setBeverage(BeverageDao.get(con, id));

                HashMap<String, String> data = new HashMap<>();
                data.put("mode", "edit");
                Scene scene = new Scene(root);
                scene.setUserData(data);
                stage.setTitle("Beverage Name Form");
                stage.setScene(scene);
                stage.show();

                tblBeverage.refresh();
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
            Parent root = FXMLLoader.load(this.getClass().getResource("/com/example/projectbd/fxml/FormBeverage.fxml"));
            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Beverage Name Form");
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
            Beverage beverage = tblBeverage.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (beverage != null) {
                BeverageDao.delete(con, beverage);
                System.out.println(beverage);
                listBeverage = FXCollections.observableList(BeverageDao.getAll(con));
                for (Beverage bev : listBeverage) {
                    System.out.println(bev);
                }
                tblBeverage.setItems(listBeverage);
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
    public void addSize(ActionEvent event) {
        Stage stage = (Stage) btnAddSize.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(this.getClass().getResource("/com/example/projectbd/fxml/FormSizeBev.fxml"));
            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Beverage Size Form");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void editSize(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnEditSize.getScene().getWindow();
        SizeBev sizeBev = tblSizeBev.getSelectionModel().getSelectedItem();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);
        if (sizeBev != null) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/FormSizeBev.fxml"));
            Parent root = loader.load();

            FormSizeBevController controller = loader.getController();
            controller.setSizeBevName(sizeBev);

            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "edit");
            Scene scene = new Scene(root);
            scene.setUserData(data);
            stage.setTitle("Beverage Size Form");
            stage.setScene(scene);
            stage.show();

            tblSizeBev.refresh();
        } else {
            alert.setHeaderText(null);
            alert.setContentText("No item has been selected to edit.");
            alert.showAndWait();
        }
    }

    @FXML
    public void deleteSize(ActionEvent event) {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            SizeBev sizeBev = tblSizeBev.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (sizeBev != null) {
                SizeBevDao.deleteSize(con, sizeBev);
                System.out.println(sizeBev);
                listSizeBev = FXCollections.observableList(SizeBevDao.getAllSize(con));
                for (SizeBev sb: listSizeBev) {
                    System.out.println(sb);
                }
                tblSizeBev.setItems(listSizeBev);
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

    public void openCategory(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnCategory.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataCategory.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Beverage Category Data");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/price-beverage.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Price Beverages");
        stage.setScene(scene);
        stage.show();
    }

}
