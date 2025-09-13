package com.example.projectbd.controller;

import com.example.projectbd.DAO.DataMembershipDao;
import com.example.projectbd.beans.Membership;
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

public class DataMembershipController implements Initializable {
    @FXML
    private Button btnEdit;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnBack;

    @FXML
    private TableView tableMember;

    @FXML
    private ObservableList<Membership> listMember;

    private Membership membership;

    public DataMembershipController() {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("initialize function");
        listMember = FXCollections.observableArrayList();

        tableMember.getColumns().clear();

        TableColumn<Membership, Integer> idCol = new TableColumn<>("ID");
        idCol.setMinWidth(50);
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Membership, String> memCol = new TableColumn<>("Customer Name");
        memCol.setMinWidth(200);
        memCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Membership, String> noTelpCol = new TableColumn<>("Phone Number");
        noTelpCol.setMinWidth(100);
        noTelpCol.setCellValueFactory(new PropertyValueFactory<>("noTelp"));

        TableColumn<Membership, Integer> totPointCol = new TableColumn<>("Total Points");
        totPointCol.setMinWidth(100);
        totPointCol.setCellValueFactory(new PropertyValueFactory<>("poin"));


        tableMember.getColumns().addAll(idCol, memCol, noTelpCol, totPointCol);

        //Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            listMember = FXCollections.observableList(DataMembershipDao.getAll(con));

            for (Membership mb : listMember) {
                System.out.println(mb);
            }

            tableMember.setItems(listMember);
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
            Parent root = FXMLLoader.load(this.getClass().getResource("/com/example/projectbd/fxml/add-membership.fxml"));
            Scene scene = new Scene(root);
            HashMap<String, String> data = new HashMap<>();
            data.put("mode", "add");
            scene.setUserData(data);
            stage.setTitle("Membership Form");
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
            Membership membership = (Membership) tableMember.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (membership != null) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/edit-membership.fxml"));
                Parent root = loader.load();

                FormAddMembershipController controller = loader.getController();
                int id = membership.getId();
                controller.setMember(DataMembershipDao.get(con, id));
                controller.setMember(membership);

                HashMap<String, String> data = new HashMap<>();
                data.put("mode", "edit");
                Scene scene = new Scene(root);
                scene.setUserData(data);
                stage.setTitle("Membership Form");
                stage.setScene(scene);
                stage.show();

                tableMember.refresh();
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
            Membership membership = (Membership) tableMember.getSelectionModel().getSelectedItem();
            ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.getButtonTypes().setAll(okButtonType);
            if (membership != null) {
                DataMembershipDao.delete(con, membership);
                System.out.println(membership);
                listMember = FXCollections.observableList(DataMembershipDao.getAll(con));
                for (Membership mb1 : listMember) {
                    System.out.println(mb1);
                }
                tableMember.setItems(listMember);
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
}

