package com.example.projectbd.controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ResourceBundle;
import com.example.projectbd.utils.ConnectionManager;

import com.example.projectbd.beans.CustomerObjeck;
import com.example.projectbd.DAO.CustomerDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class CustomerController implements Initializable {
    @FXML
    private TableView<CustomerObjeck> tabel;
    @FXML
    private TableColumn<CustomerObjeck, Integer> idColumn;
    @FXML
    private TableColumn<CustomerObjeck, String> nameColumn;
    @FXML
    private TableColumn<CustomerObjeck, String> phoneNumberColumn;
    @FXML
    private TableColumn<CustomerObjeck, Integer> totalPointColumn;

    private ObservableList<CustomerObjeck> listMember;
    public ObservableList<CustomerObjeck> getListMember() {
        return listMember;
    }

    public void setListMember(ObservableList<CustomerObjeck> listSkinCare) {
        this.listMember = listSkinCare;
        tabel.setItems(listSkinCare);
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Initialize function");
        listMember = FXCollections.observableArrayList();
        tabel.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Buat kosongin dari tabel default
        tabel.getColumns().clear();

        // Inisialisasi kolom
        TableColumn idCol = new TableColumn("ID");
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<CustomerObjeck, Integer>("id"));    // untuk kolom itu, variabel diambil dari mana

        TableColumn memberName = new TableColumn("Name");
        memberName.setMinWidth(200);
        memberName.setCellValueFactory(new PropertyValueFactory<CustomerObjeck, String>("memberName"));

        TableColumn phoneNumber = new TableColumn("Phone Number");
        phoneNumber.setMinWidth(200);
        phoneNumber.setCellValueFactory(new PropertyValueFactory<CustomerObjeck, String>("phoneNumber"));

        TableColumn totalPoint = new TableColumn("Total Poin");
        totalPoint.setMinWidth(75);
        totalPoint.setCellValueFactory(new PropertyValueFactory<CustomerObjeck, Integer>("totalPoint"));



        tabel.getColumns().addAll(idCol, memberName, phoneNumber, totalPoint);
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listMember = FXCollections.observableList(CustomerDAO.getAll(con));
            tabel.setItems(listMember);
            for (CustomerObjeck cust : listMember) {
                System.out.println(cust);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.close((PreparedStatement) con);
        }
    }
}
