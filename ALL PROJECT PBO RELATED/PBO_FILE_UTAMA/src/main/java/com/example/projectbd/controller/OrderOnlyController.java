package com.example.projectbd.controller;

import com.example.projectbd.DAO.*;
import com.example.projectbd.beans.CashierObject;
import com.example.projectbd.beans.MembershipObject;
import com.example.projectbd.utils.ConnectionManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class OrderOnlyController {
    @FXML
    private Button btnApply;

    @FXML
    private Button buttonBack;

    @FXML
    private TextField fieldNamaCustomer;

    @FXML
    private TextField fieldChange;

    @FXML
    private TextField fieldName;

    @FXML
    private TextField fxPoint;

    @FXML
    private DatePicker inputDate;

    @FXML
    private TextField totalAfterDiscount;

    @FXML
    private TextField totalPrice;

    @FXML
    private TextField fieldTelepon; // New text field for phone number

    @FXML
    private TextField totalQty;

    @FXML
    private TextField totalQtyDiscount;

    @FXML
    private Text cashText;

    @FXML
    private ChoiceBox<CashierObject> cashierBox;

    @FXML
    private TextField fieldCashUang;

    private int currentOrderNumber;

    public void setCurrentOrderNumber(int orderNumber) {
        this.currentOrderNumber = orderNumber;
    }

    private int lastGeneratedOrderNumber;

    private String selectedPaymentMethod;

    private static MembershipObject selectedMembership;

    public String getSelectedPaymentMethod() {
        return selectedPaymentMethod;
    }

    private CashierDao cashierDAO;
    private MembershipDAO membershipDAO;

    public OrderOnlyController() {
        cashierDAO = new CashierDao();
        membershipDAO = new MembershipDAO();
    }

    private Integer memberId;

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    @FXML
    public void initialize() {
        List<CashierObject> cashierList = cashierDAO.getAllCashiers();
        ObservableList<CashierObject> cashier = FXCollections.observableArrayList(cashierList);
        cashierBox.setItems(cashier);
        cashierBox.setConverter(new StringConverter<CashierObject>() {
            @Override
            public String toString(CashierObject cashier) {
                if (cashier != null) {
                    return cashier.getName();
                } else {
                    return "";
                }
            }

            @Override
            public CashierObject fromString(String string) {
                return null;
            }
        });

        fieldTelepon.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.isEmpty()) {
                MembershipObject membership = membershipDAO.getMemberByPhoneNumber(newValue);
                if (membership != null) {
                    fieldNamaCustomer.setText(membership.getName());
                } else {
                    fieldNamaCustomer.setText(""); // Kosongkan jika tidak ada anggota yang cocok
                }
            } else {
                fieldNamaCustomer.setText(""); // Kosongkan jika input kosong
            }
        });
    }

    public static MembershipObject getSelectedMembership() {
        return selectedMembership;
    }

    @FXML
    public void handleButtonBackClicked() {
        // Mendapatkan nilai dari comboBox
        CashierObject selectedCashierObject = cashierBox.getValue();

        if (selectedCashierObject == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Selection Error");
            alert.setHeaderText(null);
            alert.setContentText("Please select a cashier.");
            alert.showAndWait();
            return;
        }

        String custName = fieldNamaCustomer.getText();
        if (custName == null || custName.trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText(null);
            alert.setContentText("Customer name cannot be empty.");
            alert.showAndWait();
            return;
        }

        System.out.println(String.valueOf(selectedCashierObject.getName()));
        String phoneNumber = fieldTelepon.getText();

        MembershipObject selectedMembership = null;
        Integer membershipId = null;

        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            selectedMembership = membershipDAO.getMembershipByPhoneNumber(phoneNumber);
            if (selectedMembership == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Membership Error");
                alert.setHeaderText(null);
                alert.setContentText("Phone number does not match any membership.");
                alert.showAndWait();
                return;
            } else {
                membershipId = selectedMembership.getId();
            }
        }

        int cashierId = cashierDAO.getCashierIdByName(String.valueOf(selectedCashierObject.getName()));
        try (Connection connection = ConnectionManager.getConnection()) {
            OrderDAO orderDAO = new OrderDAO(connection);
            int generatedOrderNumber = orderDAO.insertOrder(0, custName, cashierId, membershipId);

            if (generatedOrderNumber == -1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Insert Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to insert order. Please try again.");
                alert.showAndWait();
                return;
            }

            this.lastGeneratedOrderNumber = generatedOrderNumber;
            System.out.println("Generated Order Number: " + this.lastGeneratedOrderNumber);

            Stage stage = (Stage) buttonBack.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/projectbd/fxml/orderDetails.fxml"));
            Parent root = loader.load();

            OrdersDetailController orderDetailsController = loader.getController();
            orderDetailsController.setMemberId(membershipId);
            orderDetailsController.setOrderNumber(this.lastGeneratedOrderNumber);

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException | SQLException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("An error occurred. Please try again.");
            alert.showAndWait();
        }
    }

    @FXML
    public void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnApply.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/Main.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
