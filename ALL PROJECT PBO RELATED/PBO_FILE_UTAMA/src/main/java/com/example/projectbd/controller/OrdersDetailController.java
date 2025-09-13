package com.example.projectbd.controller;

import com.example.projectbd.DAO.*;
import com.example.projectbd.beans.*;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class OrdersDetailController {

    @FXML
    private Button btnAdd;

    @FXML
    private TextField fieldJumlah;

    @FXML
    private TextField fieldNotes;

    @FXML
    private ChoiceBox<CashierObject> kasirBox;

    @FXML
    private Button btnCalculate;

    @FXML
    private TextField totalPrice;

    @FXML
    private TextField uangKembalian;

    @FXML
    private TextField inputPaymentAmount;

    @FXML
    private TextField poinField;


    @FXML
    private Button btnAdd1;

    @FXML
    private Button btnDone;

    @FXML
    private TextField namaCust;

    @FXML
    private ChoiceBox<AddsonObject> choiceAddsOn;

    @FXML
    private ChoiceBox<BeverageObject> choiceBeverage;

    @FXML
    private ChoiceBox<SizeObject> choiceSize;

    @FXML
    private TableView<AddObjectDetail> tabel;

    @FXML
    private ComboBox<PromoObject> promoBox;

    @FXML
    private ComboBox<SizeAddOnObject> boxSizeAddsOn;

    @FXML
    private ComboBox<String> choicePembayaran;

    @FXML
    private Button exit;

    private int paymentId;

    private ObservableList<OrderDetail> orderDetails = FXCollections.observableArrayList();

    private ObservableList<AddObjectDetail> AddObjectDetails = FXCollections.observableArrayList();
    private ObservableList<OrderDetail> addObjectDetails = FXCollections.observableArrayList();

    private OrderDetailsDAO beverageDAO;
    private SizeDAO sizeDAO;
    private AddOnsDao addOnsDAO;
    private ChoiceBox<CashierObject> choiceCashier;
    private CashierDao cashierDAO;
    private int orderNumber;
    private SizeAddsOnsDAO sizeAddOnsDAO;
    private PromoDao promoDAO;
    private String selectedPaymentMethod;
    private Integer memberId;

    public void setMemberId(Integer memberId) {
        this.memberId = memberId;
    }

    public void setOrderNumber(int orderNumber) {
        this.orderNumber = orderNumber;
    }

    public OrdersDetailController() {
        beverageDAO = new OrderDetailsDAO();
        sizeDAO = new SizeDAO();
        addOnsDAO = new AddOnsDao();
        cashierDAO = new CashierDao();
        sizeAddOnsDAO = new SizeAddsOnsDAO();

        AddObjectDetails = FXCollections.observableArrayList();
        promoDAO = new PromoDao();
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
        updatePromosByPaymentId();
    }

    private void updatePromosByPaymentId() {
        List<PromoObject> promos = promoDAO.getPromosByPaymentId(paymentId);
        ObservableList<PromoObject> currentPromos = promoBox.getItems();
        currentPromos.addAll(promos);
        promoBox.setItems(currentPromos);
    }

    public int getIdPaymentByPaymentName(String paymentName) {
        switch (paymentName) {
            case "Cash":
                return 1;
            case "Petra Bank":
                return 2;
        }
        return -1;
    }

    @FXML
    public void initialize() {
        List<BeverageObject> beverageList = beverageDAO.getAllBeverages();
        List<SizeObject> sizeList = sizeDAO.getAllSizes();
        List<AddsonObject> addOnList = addOnsDAO.getAllAddOns();
        List<CashierObject> cashierList = cashierDAO.getAllCashiers();

        ObservableList<BeverageObject> beverages = FXCollections.observableArrayList(beverageList);
        choiceBeverage.setItems(beverages);

        choiceBeverage.setConverter(new StringConverter<BeverageObject>() {
            @Override
            public String toString(BeverageObject beverage) {
                return beverage != null ? beverage.getName() : "";
            }

            @Override
            public BeverageObject fromString(String string) {
                return null;
            }
        });

        ObservableList<SizeObject> sizes = FXCollections.observableArrayList(sizeList);
        choiceSize.setItems(sizes);

        choiceSize.setConverter(new StringConverter<SizeObject>() {
            @Override
            public String toString(SizeObject size) {
                return size != null ? size.getSizeName() : "";
            }

            @Override
            public SizeObject fromString(String string) {
                return null;
            }
        });

        choiceBeverage.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> updateBeveragePrice());
        choiceSize.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> updateBeveragePrice());

        ObservableList<AddsonObject> addOns = FXCollections.observableArrayList(addOnList);
        choiceAddsOn.setItems(addOns);

        choiceAddsOn.setConverter(new StringConverter<AddsonObject>() {
            @Override
            public String toString(AddsonObject addOn) {
                return addOn != null ? addOn.getName() : "";
            }

            @Override
            public AddsonObject fromString(String string) {
                return null;
            }
        });

        choiceAddsOn.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                List<SizeAddOnObject> sizess = sizeAddOnsDAO.getSizesByAddOnId(newValue.getId());
                boxSizeAddsOn.setItems(FXCollections.observableArrayList(sizess));
            }
        });

        boxSizeAddsOn.setConverter(new StringConverter<SizeAddOnObject>() {
            @Override
            public String toString(SizeAddOnObject size) {
                return size != null ? size.getSizeName() : "";
            }

            @Override
            public SizeAddOnObject fromString(String string) {
                return null;
            }
        });

        tabel.getColumns().clear();

        TableColumn<AddObjectDetail, String> beverageCol = new TableColumn<>("Beverage");
        beverageCol.setMinWidth(150);
        beverageCol.setCellValueFactory(data -> {
            AddObjectDetail addObjectDetail = data.getValue();
            BeverageObject beverageObject = addObjectDetail.getBeverage();
            return new SimpleStringProperty(beverageObject != null ? beverageObject.getName() : "");
        });

        TableColumn<AddObjectDetail, String> sizeCol = new TableColumn<>("Size");
        sizeCol.setMinWidth(100);
        sizeCol.setCellValueFactory(data -> {
            AddObjectDetail addObjectDetail = data.getValue();
            SizeObject sizeObject = addObjectDetail.getSize();
            return new SimpleStringProperty(sizeObject != null ? sizeObject.getSizeName() : "");
        });

        TableColumn<AddObjectDetail, String> addonCol = new TableColumn<>("Add-on");
        addonCol.setMinWidth(50);
        addonCol.setCellValueFactory(data -> {
            AddObjectDetail addObjectDetail = data.getValue();
            AddsonObject addsonObject = addObjectDetail.getAddOn();
            return new SimpleStringProperty(addsonObject != null ? addsonObject.getName() : "");
        });

        TableColumn<AddObjectDetail, Integer> jumlahCol = new TableColumn<>("Jumlah");
        jumlahCol.setMinWidth(100);
        jumlahCol.setCellValueFactory(data -> {
            AddObjectDetail addObjectDetail = data.getValue();
            int jumlah = addObjectDetail.getJumlah();
            return new SimpleIntegerProperty(jumlah).asObject();
        });

        TableColumn<AddObjectDetail, String> notesCol = new TableColumn<>("Notes");
        notesCol.setMinWidth(100);
        notesCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNotes()));

        TableColumn<AddObjectDetail, Double> priceCol = new TableColumn<>("Price");
        priceCol.setMinWidth(100);
        priceCol.setCellValueFactory(data -> {
            AddObjectDetail addObjectDetail = data.getValue();
            return new SimpleDoubleProperty(addObjectDetail.getPrice()).asObject();
        });

        TableColumn<AddObjectDetail, String> promoCol = new TableColumn<>("Promo");
        promoCol.setMinWidth(150);
        promoCol.setCellValueFactory(data -> {
            AddObjectDetail addObjectDetail = data.getValue();
            PromoObject promoObject = addObjectDetail.getPromo();
            return new SimpleStringProperty(promoObject != null ? promoObject.getName() + " (" + promoObject.getDiscountPct() + "%)" : "");
        });

        TableColumn<AddObjectDetail, Double> afterDiscountCol = new TableColumn<>("After Discount");
        afterDiscountCol.setMinWidth(120);
        afterDiscountCol.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getPriceAfterDiscount()).asObject());

        TableColumn<AddObjectDetail, Double> addOnPriceCol = new TableColumn<>("Add On Price");
        addOnPriceCol.setMinWidth(85);
        addOnPriceCol.setCellValueFactory(data -> {
            AddObjectDetail addObjectDetail = data.getValue();
            SizeAddOnObject size = addObjectDetail.getSizeAddOn();
            return new SimpleDoubleProperty(size != null ? OrderDetailsDAO.getPriceAO(addObjectDetail.getAddOn(), size) : 0.0).asObject();
        });

        TableColumn<AddObjectDetail, Double> besarPotonganCol = new TableColumn<>("Besar Potongan");
        besarPotonganCol.setMinWidth(150);
        besarPotonganCol.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getBesarPotongan()).asObject());

        tabel.getColumns().addAll(beverageCol, jumlahCol, priceCol, sizeCol, promoCol, besarPotonganCol, afterDiscountCol);
        tabel.getColumns().addAll(addonCol, addOnPriceCol, notesCol);

        promoBox.setConverter(new StringConverter<PromoObject>() {
            @Override
            public String toString(PromoObject promo) {
                return promo != null ? promo.getName() + " (" + promo.getDiscountPct() + "%)" : "";
            }

            @Override
            public PromoObject fromString(String string) {
                return null;
            }
        });

        choiceBeverage.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                int categoryId = BeverageDao.getCategoryIdByBeverageId(newValue.getId());
                List<PromoObject> promos = PromoDao.getPromosByBeverageIdAndCategoryId(newValue.getId(), categoryId);
                promoBox.setItems(FXCollections.observableArrayList(promos));
            }
        });

        AddObjectDetails.addListener((ListChangeListener<AddObjectDetail>) change -> updateTotalPrice());
        totalPrice.textProperty().addListener((observable, oldValue, newValue) -> updatePromoPoints());

        choicePembayaran.setItems(FXCollections.observableArrayList("Cash", "Petra Bank"));
        choicePembayaran.setValue("Cash");

        choicePembayaran.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if ("Petra Bank".equals(newValue)) {
                double totalNumeric = extractNumericValue(totalPrice.getText());
                inputPaymentAmount.setText(String.valueOf(totalNumeric));
                uangKembalian.setText("");
            } else {
                inputPaymentAmount.setText("");
            }
        });
    }

    private void updatePromoPoints() {
        if (OrderOnlyController.getSelectedMembership() != null) {
            try {
                double total = NumberFormat.getCurrencyInstance(new Locale("id", "ID")).parse(totalPrice.getText()).doubleValue();
                int points = (int) (total / 10000);
                poinField.setText(String.valueOf(points));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            poinField.setText("");
        }
    }

    private void updateBeveragePrice() {
        BeverageObject selectedBeverage = choiceBeverage.getValue();
        SizeObject selectedSize = choiceSize.getValue();
        if (selectedBeverage != null && selectedSize != null) {
            double price = OrderDetailsDAO.getPriceByBeverageAndSize(selectedBeverage.getId(), selectedSize.getId());
            selectedBeverage.setPrice(price);
        }
    }

    @FXML
    public void handleResetButton() {
        choiceBeverage.setValue(null);
        choiceSize.setValue(null);
        choiceAddsOn.setValue(null);
        boxSizeAddsOn.setValue(null);
        fieldNotes.setText("");
        fieldJumlah.setText("");
        promoBox.setValue(null);
    }

    private void updateTotalPrice() {
        double total = AddObjectDetails.stream().mapToDouble(AddObjectDetail::getPriceAfterDiscount).sum();
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        String formattedTotal = currencyFormatter.format(total);
        totalPrice.setText(formattedTotal);

        int points = (int) (total / 10000);
        poinField.setText(String.valueOf(points));
    }


    @FXML
    public void handleCalculateAndFinalizeOrder() {
        try {
            double total = OrderDetailsDAO.calculateTotalPrice(orderNumber);
            NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
            String formattedTotal = currencyFormatter.format(total);
            totalPrice.setText(formattedTotal);

            double paymentAmount = Double.parseDouble(inputPaymentAmount.getText());
            double change = paymentAmount - total;
            String formattedChange = currencyFormatter.format(change);
            uangKembalian.setText(formattedChange);

            int point;
            if (poinField.getText().isEmpty()) {
                point = 0;
            } else {
                point = Integer.parseInt(poinField.getText());
            }

            if (paymentAmount < total) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Payment Error");
                alert.setHeaderText(null);
                alert.setContentText("The payment amount cannot be less than the total price.");
                alert.showAndWait();
                return;
            }

            String selectedPayment = choicePembayaran.getValue();
            int paymentId = getIdPaymentByPaymentName(selectedPayment);

            boolean success = OrderDAO.updateOrderWithPayment(orderNumber, total, change, paymentAmount, point, paymentId);
            if (!success) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Update Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to update order with payment details. Please try again.");
                alert.showAndWait();
            } else {
                System.out.println(memberId);
                if (memberId != null) {
                    success = MembershipDAO.updateMemberPoints(memberId, point);
                    if (!success) {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Update Error");
                        alert.setHeaderText(null);
                        alert.setContentText("Failed to update member points. Please try again.");
                        alert.showAndWait();
                    }
                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText(null);
                alert.setContentText("Order updated successfully with payment details.");
                alert.showAndWait();
            }
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText(null);
            alert.setContentText("Please enter valid numeric values.");
            alert.showAndWait();
        }
    }

    @FXML
    public void handleAddButtonClicked() throws IOException {
        BeverageObject selectedBeverage = choiceBeverage.getValue();
        SizeObject selectedSize = choiceSize.getValue();
        AddsonObject selectedAddOn = choiceAddsOn.getValue();
        PromoObject selectedPromo = promoBox.getValue();
        SizeAddOnObject selectedSizeAddsOn = boxSizeAddsOn.getValue();

        if (fieldJumlah.getText().isEmpty() || selectedBeverage == null || selectedSize == null || (selectedAddOn != null && selectedSizeAddsOn == null)) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Validation Error");
            alert.setHeaderText(null);
            alert.setContentText("Please make sure all fields are selected.");
            alert.showAndWait();
            return;
        }

        int jumlah = Integer.parseInt(fieldJumlah.getText());
        String notes = fieldNotes.getText();
        double price = selectedBeverage != null ? selectedBeverage.getPrice() : 0.0;
        double discountPct = selectedPromo != null ? selectedPromo.getDiscountPct() : 0.0;
        double priceAfterDiscount = (price - (price * (discountPct / 100))) * jumlah;
        double besarPotongan = (price * (discountPct / 100)) * jumlah;
        Integer promoId = selectedPromo != null ? selectedPromo.getId() : null;

        int priceBevId = OrderDetailsDAO.getPriceBevId(selectedBeverage, selectedSize);

        if (priceBevId == 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Insert Error");
            alert.setHeaderText(null);
            alert.setContentText("Failed to find the price for the selected beverage and size.");
            alert.showAndWait();
            return;
        }

        AddObjectDetail newAddObjectDetail = new AddObjectDetail(selectedBeverage, selectedSize, selectedAddOn, jumlah, notes, selectedPromo, priceAfterDiscount, selectedSizeAddsOn, besarPotongan, promoId);

        int generatedId = OrderDetailsDAO.insertOrderDetailAndGetId(newAddObjectDetail, orderNumber);
        if (generatedId == -1) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Insert Error");
            alert.setHeaderText(null);
            alert.setContentText("Failed to insert order detail. Please try again.");
            alert.showAndWait();
        } else {
            newAddObjectDetail.setId(generatedId);
            AddObjectDetails.add(newAddObjectDetail);

            tabel.setItems(AddObjectDetails);

            // Update total price and points
            updateTotalPrice();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Order detail inserted successfully.");
            alert.showAndWait();
        }

        if ("Petra Bank".equals(choicePembayaran.getValue())) {
            double totalNumeric = extractNumericValue(totalPrice.getText());
            inputPaymentAmount.setText(String.valueOf(totalNumeric));
            uangKembalian.setText("");
        }
        handleResetButton();
    }


    private double extractNumericValue(String formattedString) {
        if (formattedString == null || formattedString.isEmpty()) {
            return 0.0; // atau nilai default lainnya
        }
        String numericString = formattedString.replaceAll("[^\\d]", "");
        if (numericString.isEmpty()) {
            return 0.0; // atau nilai default lainnya
        }
        return Double.parseDouble(numericString) / 100; // Bagi dengan 100 untuk mengatasi dua desimal
    }



    @FXML
    public void handleBackButton() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/orderONLY.fxml"));
            Stage stage = (Stage) exit.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("An error occurred. Please try again.");
            alert.showAndWait();
        }
    }

    @FXML
    public void handleDeleteButtonClicked() {
        AddObjectDetail selectedDetail = tabel.getSelectionModel().getSelectedItem();
        if (selectedDetail == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Delete Error");
            alert.setHeaderText(null);
            alert.setContentText("Please select a detail to delete.");
            alert.showAndWait();
            return;
        }

        boolean success = OrderDetailsDAO.deleteOrderDetail(selectedDetail.getId());
        if (!success) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Delete Error");
            alert.setHeaderText(null);
            alert.setContentText("Failed to delete order detail. Please try again.");
            alert.showAndWait();
        } else {
            AddObjectDetails.remove(selectedDetail);
            tabel.setItems(AddObjectDetails);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Order detail deleted successfully.");
            alert.showAndWait();
        }
    }}