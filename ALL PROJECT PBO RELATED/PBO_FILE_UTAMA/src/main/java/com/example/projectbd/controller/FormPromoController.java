package com.example.projectbd.controller;

import com.example.projectbd.DAO.PaymentDAO;
import com.example.projectbd.beans.Beverage;
import com.example.projectbd.beans.Payment;
import com.example.projectbd.beans.Promo;
import com.example.projectbd.DAO.BeverageDao;
import com.example.projectbd.DAO.CategoryDao;
import com.example.projectbd.DAO.PaymentDAO;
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
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;

public class FormPromoController implements Initializable {
    @FXML
    private TextField txtPromoName;
    @FXML
    private TextField txtDiscount;
    @FXML
    private DatePicker dateStart;
    @FXML
    private DatePicker dateEnd;
    @FXML
    private ComboBox<String> cmbBeverage;
    @FXML
    private ComboBox<String> cmbCategory;
    @FXML
    private ComboBox<String> cmbPayment;
    @FXML
    private Button btnDone;
    @FXML
    private Button btnCancel;
    @FXML
    private Pane frmPane;
    private Promo promo;
    private PromoController promoController;
    private ObservableList<String> cmbBeverageList;
    private ObservableList<String> cmbCategoryList;
    private ObservableList<String> cmbPaymentList;
    private HashMap<String, String> parameters = new HashMap<>();

    public FormPromoController() {
    }

    public void setPromoController(PromoController promoController) {
        this.promoController = promoController;
    }

    public void setPromo(Promo promo) {
        this.promo = promo;
        txtPromoName.setText(promo.getPromo_name());
        txtDiscount.setText(String.valueOf(promo.getDiscount_pct()));
        dateStart.setValue(LocalDate.parse(promo.getStart_date()));
        dateEnd.setValue(LocalDate.parse(promo.getEnd_date()));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initialize function");
        cmbBeverageList = FXCollections.observableArrayList();
        cmbCategoryList = FXCollections.observableArrayList();
        cmbPaymentList = FXCollections.observableArrayList();

        // Inisialisasi data
        Connection con = null;
        try {
            con = ConnectionManager.getConnection();
            // Data Beverage untuk combobox
            ArrayList<Beverage> listBeverage = BeverageDao.getAllBeverages(con);
            for (Beverage beverage : listBeverage) {
                String beverageName = beverage.getName();
                if (!cmbBeverageList.contains(beverageName)) {
                    cmbBeverageList.add(beverageName);
                }
            }
            cmbBeverage.setItems(cmbBeverageList);

            // Data Category untuk combobox
            ArrayList<String> listCategory = CategoryDao.getAllName(con);
            for (String category : listCategory) {
                if (!cmbCategoryList.contains(category)) {
                    cmbCategoryList.add(category);
                }
            }
            cmbCategory.setItems(cmbCategoryList);

            // Data Payment untuk combobox
            ArrayList<Payment> listPayment = PaymentDAO.getAllPayments(con);
            for (Payment payment : listPayment) {
                String paymentType = payment.getPayment_type();
                if (!cmbPaymentList.contains(paymentType) && !paymentType.equalsIgnoreCase("none")) {
                    cmbPaymentList.add(paymentType);
                }
            }
            cmbPayment.setItems(cmbPaymentList);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            ConnectionManager.closeConnection(con);
        }
    }

    @FXML
    public void save(ActionEvent event) {
        parameters = (HashMap<String, String>) frmPane.getScene().getWindow().getScene().getUserData();
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Dialog<String> dialog = new Dialog<>();
        Connection con = null;

        try {
            con = ConnectionManager.getConnection();

            if (cmbBeverage.getValue() == null && cmbCategory.getValue() == null && cmbPayment.getValue() == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText(null);
                alert.setContentText("Please choose at least one promo type.");
                alert.showAndWait();
                return;
            }

            if (parameters.get("mode").equalsIgnoreCase("add")) {
                if (!txtPromoName.getText().isBlank() && !txtDiscount.getText().isBlank() && dateStart.getValue() != null && dateEnd.getValue() != null) {
                    Promo promo = new Promo();
                    promo.setPromo_name("Promo " + txtPromoName.getText());
                    promo.setDiscount_pct(Double.parseDouble(txtDiscount.getText()));
                    promo.setStart_date(String.valueOf(dateStart.getValue()));
                    promo.setEnd_date(String.valueOf(dateEnd.getValue()));
                    if (cmbBeverage.getValue() != null) {
                        promo.setBeverage_id_beverage(PromoDao.getBeverageId(con, String.valueOf(cmbBeverage.getValue())));
                    } else {
                        promo.setBeverage_id_beverage(null);
                    }
                    if (cmbCategory.getValue() != null) {
                        promo.setCategory_bev_id_category(PromoDao.getCategoryId(con, String.valueOf(cmbCategory.getValue())));
                    } else {
                        promo.setCategory_bev_id_category(null);
                    }
                    if (cmbPayment.getValue() != null) {
                        promo.setPayment_id_payment(PromoDao.getPaymentId(con, cmbPayment.getValue()));
                    } else {
                        promo.setPayment_id_payment(null);
                    }
                    PromoDao.save(con, promo);
                    System.out.println(promo);
                    dialog.setContentText("Data has been added!");
                }
                else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Edit Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Please fill in all the fields.");
                    alert.showAndWait();
                }
            }
            else if (parameters.get("mode").equalsIgnoreCase("edit")) {
                String[] params = new String[8];
                params[0] = txtPromoName.getText();
                params[1] = String.valueOf(dateStart.getValue());
                params[2] = String.valueOf(dateEnd.getValue());
                params[3] = txtDiscount.getText();
                params[4] = (cmbBeverage.getValue() != null) ? String.valueOf(PromoDao.getBeverageId(con, cmbBeverage.getValue())) : null;
                params[5] = (cmbCategory.getValue() != null) ? String.valueOf(PromoDao.getCategoryId(con, cmbCategory.getValue())) : null;
                params[6] = (cmbPayment.getValue() != null) ? String.valueOf(PromoDao.getPaymentId(con, cmbPayment.getValue())) : null;
                params[7] = String.valueOf(promo.getId_promo());
                PromoDao.update(con, params);
                dialog.setContentText("Data has been edited!");
            }
            else {
                dialog.setContentText("Data has been saved!");
            }

            Stage stage = (Stage) btnDone.getScene().getWindow();
            try {
                Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataPromo.fxml"));
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
        }
        dialog.getDialogPane().getButtonTypes().add(okButtonType);
        dialog.showAndWait();
    }

    @FXML
    public void cancel() {
        Stage stage = (Stage) btnCancel.getScene().getWindow();
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/DataPromo.fxml"));
            Scene scene = new Scene(root);
            stage.setTitle("Promo Data");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

}