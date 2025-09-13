package com.example.projectbd.controller;

import com.example.projectbd.beans.AddOns;
import com.example.projectbd.beans.SizeAo;
import com.example.projectbd.DAO.AddOnsDao;
import com.example.projectbd.DAO.SizeAoDao;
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

public class  DataAddOnsController implements Initializable {
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnBack;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnAddSize;
    @FXML
    private Button btnEditSize;
    @FXML
    private TableView<AddOns> tblAddOns;
    @FXML
    private ObservableList<AddOns> listAddOns;
    @FXML
    private TableView<SizeAo> tblSizeAo;
    @FXML
    private ObservableList<SizeAo> listSizeAo;
    private AddOns addOns;
    private SizeAo sizeAo;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // TABEL ADD ONS
        System.out.println("initialize function");
        listAddOns = FXCollections.emptyObservableList();

        //kosongkan tabel
        tblAddOns.getColumns().clear();
        //inisialisasi kolom
        TableColumn idCol = new TableColumn("No");
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<AddOns, Integer>("id"));

        TableColumn addOnsCol = new TableColumn("Add Ons Name");
        addOnsCol.setMinWidth(100);
        addOnsCol.setCellValueFactory(new PropertyValueFactory<AddOns, String>("name"));

        tblAddOns.getColumns().addAll(idCol, addOnsCol);

        // TABEL SIZE AO
        listSizeAo = FXCollections.emptyObservableList();

        //kosongkan tabel
        tblSizeAo.getColumns().clear();
        //inisialisasi kolom
        TableColumn idAoCol = new TableColumn("No");
        idAoCol.setMinWidth(50);
        idAoCol.setCellValueFactory(new PropertyValueFactory<AddOns, Integer>("id"));

        TableColumn sizeAoCol = new TableColumn("Add Ons Size");
        sizeAoCol.setMinWidth(100);
        sizeAoCol.setCellValueFactory(new PropertyValueFactory<AddOns, String>("name"));

        tblSizeAo.getColumns().addAll(idAoCol, sizeAoCol);


        //Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listAddOns = FXCollections.observableList(AddOnsDao.getAll(con));
            for (AddOns ao : listAddOns) {
                System.out.println(ao);
            }
            tblAddOns.setItems(listAddOns);

            listSizeAo = FXCollections.observableList(SizeAoDao.getAllSize(con));
            for (SizeAo sao : listSizeAo) {
                System.out.println(sao);
            }
            tblSizeAo.setItems(listSizeAo);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }


    //TABEL NAMA ADD ON
    @FXML
    public void editData(ActionEvent event) throws IOException {
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            Stage stage = (Stage) btnEdit.getScene().getWindow();
            AddOns addOns = tblAddOns.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (addOns != null) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/FormAddOns.fxml"));
                Parent root = loader.load();

                FormAddOnsController controller = loader.getController();
                int id = addOns.getId();
                controller.setAddOnsName(AddOnsDao.get(con, id));

                HashMap<String, String> data = new HashMap<>();
                data.put("mode", "edit");
                Scene scene = new Scene(root);
                scene.setUserData(data);
                stage.setTitle("Add-Ons Data");
                stage.setScene(scene);
                stage.show();

                tblAddOns.refresh();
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
            Parent root = FXMLLoader.load(this.getClass().getResource("/com/example/projectbd/fxml/FormAddOns.fxml"));
            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Add-Ons Name Form");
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
            AddOns addOns = tblAddOns.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (addOns != null) {
                AddOnsDao.delete(con, addOns);
                System.out.println(addOns);
                listAddOns = FXCollections.observableList(AddOnsDao.getAll(con));
                for (AddOns ao : listAddOns) {
                    System.out.println(ao);
                }
                tblAddOns.setItems(listAddOns);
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

    // TABEL SIZE ADD ON

    @FXML
    public void addSize(ActionEvent event) {
        Stage stage = (Stage) btnAddSize.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(this.getClass().getResource("/com/example/projectbd/fxml/FormSizeAo.fxml"));
            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Add-Ons Size Form");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void editSize(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnEditSize.getScene().getWindow();
        SizeAo sizeAo = tblSizeAo.getSelectionModel().getSelectedItem();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);
        if (sizeAo != null) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/FormSizeAo.fxml"));
            Parent root = loader.load();

            FormSizeAoController controller = loader.getController();
            controller.setSizeAoName(sizeAo);

            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "edit");
            Scene scene = new Scene(root);
            scene.setUserData(data);
            stage.setTitle("Add-Ons Size Form");
            stage.setScene(scene);
            stage.show();

            tblSizeAo.refresh();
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
            SizeAo sizeAo = tblSizeAo.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (sizeAo != null) {
                SizeAoDao.deleteSize(con, sizeAo);
                System.out.println(sizeAo);
                listSizeAo = FXCollections.observableList(SizeAoDao.getAllSize(con));
                for (SizeAo sao: listSizeAo) {
                    System.out.println(sao);
                }
                tblSizeAo.setItems(listSizeAo);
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
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/price-add-ons.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Price Add-Ons");
        stage.setScene(scene);
        stage.show();
    }

}
