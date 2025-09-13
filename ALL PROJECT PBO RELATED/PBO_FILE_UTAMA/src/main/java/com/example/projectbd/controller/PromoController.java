package com.example.projectbd.controller;

import com.example.projectbd.beans.Promo;
import com.example.projectbd.DAO.PromoDao;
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

public class PromoController implements Initializable {
    @FXML
    private TableView<Promo> tblPromo;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnBack;
    private ObservableList<Promo> listPromo;
    private PromoController promoController;

    public PromoController getPromoController() {
        return promoController;
    }

    public void setPromoController(PromoController promoController) {
        this.promoController = promoController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initialize function");

        listPromo = FXCollections.observableArrayList();
        tblPromo.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Buat kosongin dari tabel default
        tblPromo.getColumns().clear();

        // Inisialisasi kolom
        TableColumn idCol = new TableColumn("ID");
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<Promo, Integer>("id_promo"));    // untuk kolom itu, variabel diambil dari mana

        TableColumn promoTypeCol = new TableColumn("Promo Name");
        promoTypeCol.setMinWidth(235);
        promoTypeCol.setCellValueFactory(new PropertyValueFactory<Promo, String>("promo_name"));

        TableColumn startDateCol = new TableColumn("Start Date");
        startDateCol.setMinWidth(100);
        startDateCol.setCellValueFactory(new PropertyValueFactory<Promo, String>("start_date"));

        TableColumn endDateCol = new TableColumn("End Date");
        endDateCol.setMinWidth(100);
        endDateCol.setCellValueFactory(new PropertyValueFactory<Promo, String>("end_date"));

        TableColumn discPctCol = new TableColumn("Disc %");
        discPctCol.setMinWidth(70);
        discPctCol.setCellValueFactory(new PropertyValueFactory<Promo, Double>("discount_pct"));

        tblPromo.getColumns().addAll(idCol, promoTypeCol, startDateCol, endDateCol, discPctCol);

        // Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listPromo = FXCollections.observableList(PromoDao.getAll(con));
            tblPromo.setItems(listPromo);
            for (Promo promo : listPromo) {
                System.out.println(promo);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    @FXML
    public void create() {
        Stage stage = (Stage) btnAdd.getScene().getWindow();
        try {
            FXMLLoader loader = new FXMLLoader(this.getClass().getResource("/com/example/projectbd/fxml/FormPromo.fxml"));
            Parent root = loader.load();
            FormPromoController controller = loader.getController();
            controller.setPromoController(this);

            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    public void edit() {
        Promo selected = tblPromo.getSelectionModel().getSelectedItem();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);

        if (selected != null) {
            Stage stage = (Stage) btnEdit.getScene().getWindow();
            try {
                FXMLLoader loader = new FXMLLoader(this.getClass().getResource("/com/example/projectbd/fxml/FormPromo.fxml"));
                Parent root = loader.load();
                FormPromoController controller = loader.getController();
                controller.setPromo(selected);

                Scene scene = new Scene(root);
                HashMap<String, String> data = new HashMap<>();
                data.put("mode", "edit");
                scene.setUserData(data);
                stage.setTitle("Promo Form");
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        } else {
            alert.setHeaderText(null);
            alert.setContentText("No item has been selected to edit.");
            alert.showAndWait();
        }
    }

    @FXML
    public void delete() {
        Promo selected = tblPromo.getSelectionModel().getSelectedItem();
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            PromoDao.delete(selected);
            tblPromo.getItems().remove(selected);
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
        stage.setScene(scene);
        stage.show();
    }
}
