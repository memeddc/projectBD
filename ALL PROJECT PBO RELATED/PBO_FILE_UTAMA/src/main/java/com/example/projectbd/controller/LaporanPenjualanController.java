package com.example.projectbd.controller;


import com.example.projectbd.beans.LaporanPenjualanAddOns;
import com.example.projectbd.beans.LaporanPenjualanBeverage;
import com.example.projectbd.beans.Promo;
import com.example.projectbd.DAO.LaporanPenjualanDao;
import com.example.projectbd.utils.ConnectionManager;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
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
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

public class LaporanPenjualanController implements Initializable {
    @FXML
    private Button btnBack;

    @FXML
    private Button btnExport;

    @FXML
    private AnchorPane frmPane;
    @FXML
    private DatePicker dpStart;
    @FXML
    private DatePicker dpEnd;

    @FXML
    private TableView<LaporanPenjualanAddOns> tblPenjualanAddOns;

    @FXML
    private TableView<LaporanPenjualanBeverage> tblPenjualanBeverage;

    private ObservableList<LaporanPenjualanBeverage> listLaporanPenjualanBeverage;
    private ObservableList<LaporanPenjualanAddOns> listLaporanPenjualanAddOns;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initialize function");

        listLaporanPenjualanBeverage = FXCollections.observableArrayList();
        tblPenjualanBeverage.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Buat kosongin dari tabel default
        tblPenjualanBeverage.getColumns().clear();

        // Inisialisasi kolom
        TableColumn nameCol = new TableColumn("Name Beverage");
        nameCol.setMinWidth(200);
        nameCol.setCellValueFactory(new PropertyValueFactory<Promo, String>("name"));

        TableColumn quantity = new TableColumn("Quantity");
        quantity.setMinWidth(100);
        quantity.setCellValueFactory(new PropertyValueFactory<LaporanPenjualanBeverage, Integer>("qty"));

        TableColumn totalPrice = new TableColumn("Total Price");
        totalPrice.setMinWidth(100);
        totalPrice.setCellValueFactory(new PropertyValueFactory<LaporanPenjualanBeverage, Integer>("totalPrice"));

        tblPenjualanBeverage.getColumns().addAll(nameCol, quantity, totalPrice);


        listLaporanPenjualanAddOns = FXCollections.observableArrayList();
        tblPenjualanAddOns.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Buat kosongin dari tabel default
        tblPenjualanAddOns.getColumns().clear();

        // Inisialisasi kolom
        TableColumn nameCol1 = new TableColumn("Name Add-Ons");
        nameCol1.setMinWidth(200);
        nameCol1.setCellValueFactory(new PropertyValueFactory<Promo, String>("name"));

        TableColumn quantity1 = new TableColumn("Quantity");
        quantity1.setMinWidth(100);
        quantity1.setCellValueFactory(new PropertyValueFactory<LaporanPenjualanBeverage, Integer>("qty"));

        TableColumn totalPrice1 = new TableColumn("Total Price");
        totalPrice1.setMinWidth(100);
        totalPrice1.setCellValueFactory(new PropertyValueFactory<LaporanPenjualanBeverage, Integer>("totalPrice"));

        tblPenjualanAddOns.getColumns().addAll(nameCol1, quantity1, totalPrice1);
    }

    @FXML
    public void export() {
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);
        if(dpStart.getValue() != null && dpEnd.getValue() !=null) {
            FileChooser chooser = new FileChooser();
            FileChooser.ExtensionFilter excelFilter = new FileChooser.ExtensionFilter("Microsoft Excel Spreadsheet (*.xlsx)", "*.xlsx");
            FileChooser.ExtensionFilter pdfFilter = new FileChooser.ExtensionFilter("Portable Document Format files (*.pdf)", "*.pdf");
            chooser.getExtensionFilters().add(pdfFilter);
            chooser.getExtensionFilters().add(excelFilter);

            chooser.setInitialDirectory(new File("C:\\Users"));
            File file = chooser.showSaveDialog(tblPenjualanAddOns.getScene().getWindow());
            FileChooser.ExtensionFilter selectedFilter = chooser.getSelectedExtensionFilter();

            if (file != null) {
                if (selectedFilter.getExtensions().get(0).equalsIgnoreCase("*.xlsx")) {
                    exportToExcel(file);
                }
                if (selectedFilter.getExtensions().get(0).equalsIgnoreCase("*.pdf")) {
                    exportToPdf(file);
                }
            }
        }else{
            alert.setHeaderText(null);
            alert.setContentText("Please select both start and end dates.");
            alert.showAndWait();
        }
    }

    private void exportToPdf(File file) {
        System.out.println(file.getAbsolutePath());
        PdfDocument pdfDoc = null;
        try {
            pdfDoc = new PdfDocument(new PdfWriter(file.getAbsolutePath()));
            Document doc = new Document(pdfDoc);

            // Judul untuk Laporan Penjualan Beverage
            Paragraph titleBev = new Paragraph("Beverage Sales Report")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBold()
                    .setFontSize(18)
                    .setMarginBottom(20);
            doc.add(titleBev);

            Table tableBev = new Table(UnitValue.createPercentArray(new float[] {40, 20, 40})).useAllAvailableWidth();

            // Header Table Beverage
            for (int i = 0; i < tblPenjualanBeverage.getColumns().size(); i++) {
                TableColumn col = (TableColumn) tblPenjualanBeverage.getColumns().get(i);
                Cell headerCell = new Cell();
                Paragraph header = new Paragraph(col.getText());
                header.setTextAlignment(TextAlignment.CENTER);
                header.setBold();

                headerCell.add(header);
                tableBev.addCell(headerCell);
            }

            // Data Table Beverage
            for (int i = 0; i < tblPenjualanBeverage.getItems().size(); i++) {
                LaporanPenjualanBeverage data = (LaporanPenjualanBeverage) tblPenjualanBeverage.getItems().get(i);

                // Data nama beverage
                Paragraph nameParagraph = new Paragraph(data.getName());
                Cell nameCell = new Cell().add(nameParagraph);
                tableBev.addCell(nameCell);

                // Data quantity
                Paragraph qtyParagraph = new Paragraph(String.valueOf(data.getQty()));
                Cell qtyCell = new Cell().add(qtyParagraph);
                tableBev.addCell(qtyCell);

                // Data total price
                Paragraph totalPriceParagraph = new Paragraph(String.valueOf(data.getTotalPrice()));
                Cell totalPriceCell = new Cell().add(totalPriceParagraph);
                tableBev.addCell(totalPriceCell);
            }

            doc.add(tableBev);

            doc.add(new Paragraph("\n"));

            // Judul untuk Laporan Penjualan Add-Ons
            Paragraph titleAO = new Paragraph("Add-Ons Sales Report")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBold()
                    .setFontSize(18)
                    .setMarginBottom(20);
            doc.add(titleAO);

            Table tableAO = new Table(UnitValue.createPercentArray(new float[] {40, 20, 40})).useAllAvailableWidth();

            // Header Table Add-Ons
            for (int i = 0; i < tblPenjualanAddOns.getColumns().size(); i++) {
                TableColumn col = (TableColumn) tblPenjualanAddOns.getColumns().get(i);
                Cell headerCell = new Cell();
                Paragraph header = new Paragraph(col.getText());
                header.setTextAlignment(TextAlignment.CENTER);
                header.setBold();

                headerCell.add(header);
                tableAO.addCell(headerCell);
            }

            // Data Table Add-Ons
            for (int i = 0; i < tblPenjualanAddOns.getItems().size(); i++) {
                LaporanPenjualanAddOns data = (LaporanPenjualanAddOns) tblPenjualanAddOns.getItems().get(i);

                // Data nama add-ons
                Paragraph nameParagraph = new Paragraph(data.getName());
                Cell nameCell = new Cell().add(nameParagraph);
                tableAO.addCell(nameCell);

                // Data quantity
                Paragraph qtyParagraph = new Paragraph(String.valueOf(data.getQty()));
                Cell qtyCell = new Cell().add(qtyParagraph);
                tableAO.addCell(qtyCell);

                // Data total price
                Paragraph totalPriceParagraph = new Paragraph(String.valueOf(data.getTotalPrice()));
                Cell totalPriceCell = new Cell().add(totalPriceParagraph);
                tableAO.addCell(totalPriceCell);
            }

            doc.add(tableAO);
            doc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }


    private void exportToExcel(File file) {
        XSSFWorkbook workbook = new XSSFWorkbook();
        System.out.println(file.getAbsolutePath());

        FileOutputStream out = null;
        Connection con = null;

        try {
            con = ConnectionManager.getConnection();

            //Beverage sheet
            XSSFSheet beverageSheet = workbook.createSheet("Beverage Sales Report");
            int beverageRowId = 0;

            //Header Title
            XSSFFont titleFont = workbook.createFont();
            titleFont.setBold(true);
            CellStyle titleStyle = workbook.createCellStyle();
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            XSSFFont headerFont = workbook.createFont();
            headerFont.setBold(true);
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFont(headerFont);

            XSSFRow beverageTitleRow = beverageSheet.createRow(beverageRowId++);
            XSSFCell beverageTitleCell = beverageTitleRow.createCell(0);
            beverageTitleCell.setCellValue("Beverage Sales Report");
            beverageTitleCell.setCellStyle(titleStyle);

            beverageSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, tblPenjualanBeverage.getColumns().size() - 1));

            // Export Header untuk Beverage
            XSSFRow beverageHeaderRow = beverageSheet.createRow(beverageRowId++);
            Object[] beverageHeaderArr = tblPenjualanBeverage.getColumns().toArray();

            int cellCounter = 0;
            for (Object obj : beverageHeaderArr) {
                XSSFCell cell = beverageHeaderRow.createCell(cellCounter++);
                cell.setCellValue(((TableColumn) obj).getText());
                cell.setCellStyle(headerStyle);
            }

            // Export Data untuk Beverage
            LocalDate startDate = dpStart.getValue();
            LocalDate endDate = dpEnd.getValue();
            Map<String, Object[]> beverageData = LaporanPenjualanDao.getAllArrayObjectBev(con, startDate, endDate);
            Set<String> beverageKeyid = beverageData.keySet();

            for (String key : beverageKeyid) {
                XSSFRow row = beverageSheet.createRow(beverageRowId++);
                Object[] objectArr = beverageData.get(key);
                int cellid = 0;

                for (Object obj : objectArr) {
                    XSSFCell cell = row.createCell(cellid++);
                    cell.setCellValue(String.valueOf(obj));
                }
            }

            //Add-Ons sheet
            XSSFSheet addOnsSheet = workbook.createSheet("Add-Ons Sales Report");
            int addOnsRowId = 0;

            XSSFRow addOnsTitleRow = addOnsSheet.createRow(addOnsRowId++);
            XSSFCell addOnsTitleCell = addOnsTitleRow.createCell(0);
            addOnsTitleCell.setCellValue("Add-Ons Sales Report");
            addOnsTitleCell.setCellStyle(titleStyle);

            addOnsSheet.addMergedRegion(new CellRangeAddress(0, 0, 0, tblPenjualanAddOns.getColumns().size() - 1));

            // Export Header untuk Add-Ons
            XSSFRow addOnsHeaderRow = addOnsSheet.createRow(addOnsRowId++);
            Object[] addOnsHeaderArr = tblPenjualanAddOns.getColumns().toArray();

            cellCounter = 0;
            for (Object obj : addOnsHeaderArr) {
                XSSFCell cell = addOnsHeaderRow.createCell(cellCounter++);
                cell.setCellValue(((TableColumn) obj).getText());
                cell.setCellStyle(headerStyle);
            }

            // Export Data untuk Add-Ons
            Map<String, Object[]> addOnsData = LaporanPenjualanDao.getAllArrayObjectAO(con, startDate, endDate);
            Set<String> addOnsKeyid = addOnsData.keySet();

            for (String key : addOnsKeyid) {
                XSSFRow row = addOnsSheet.createRow(addOnsRowId++);
                Object[] objectArr = addOnsData.get(key);
                int cellid = 0;

                for (Object obj : objectArr) {
                    XSSFCell cell = row.createCell(cellid++);
                    cell.setCellValue(String.valueOf(obj));
                }
            }

            out = new FileOutputStream(file);
            workbook.write(out);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
            try {
                if (out != null) {
                    out.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    public void choose(ActionEvent event) {
        ButtonType okButtonType = new ButtonType("OK", ButtonBar.ButtonData.OK_DONE);
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.getButtonTypes().setAll(okButtonType);

        LocalDate startDate = dpStart.getValue();
        LocalDate endDate = dpEnd.getValue();

        if (startDate != null && endDate != null) {

            // Inisialisasi data
            Connection con = null;
            try {
                con = ConnectionManager.getConnection();
                listLaporanPenjualanBeverage = FXCollections.observableList(LaporanPenjualanDao.getAllBev(con, startDate, endDate));
                tblPenjualanBeverage.setItems(listLaporanPenjualanBeverage);

                listLaporanPenjualanAddOns = FXCollections.observableList(LaporanPenjualanDao.getAllAddOns(con, startDate, endDate));
                tblPenjualanAddOns.setItems(listLaporanPenjualanAddOns);

            } catch (SQLException e) {
                System.out.println(e.getMessage());
            } finally {
                ConnectionManager.closeConnection(con);
            }
        } else {
            alert.setHeaderText(null);
            alert.setContentText("Please select both start and end dates.");
            alert.showAndWait();
        }
    }

    @FXML
    public void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/MenuLaporan.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Report Menu");
        stage.setScene(scene);
        stage.show();
    }
}