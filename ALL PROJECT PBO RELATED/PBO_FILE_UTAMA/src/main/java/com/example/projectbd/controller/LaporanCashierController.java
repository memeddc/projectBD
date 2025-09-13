package com.example.projectbd.controller;

import com.example.projectbd.beans.LaporanCashier;
import com.example.projectbd.beans.LaporanPromo;
import com.example.projectbd.beans.Promo;
import com.example.projectbd.DAO.LaporanCashierDao;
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
import javafx.scene.layout.Pane;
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

public class LaporanCashierController implements Initializable {
    @FXML
    private TableView tblLaporanCashier;
    @FXML
    private Button btnExport;
    @FXML
    private Button btnBack;
    @FXML
    private Pane frmPane;
    @FXML
    private DatePicker dpStart;
    @FXML
    private DatePicker dpEnd;

    private ObservableList<LaporanCashier> listLaporanCashier;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initialize function");

        listLaporanCashier = FXCollections.observableArrayList();
        tblLaporanCashier.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Buat kosongin dari tabel default
        tblLaporanCashier.getColumns().clear();

        // Inisialisasi kolom
        TableColumn idCashierCol = new TableColumn("Cashier ID");
        idCashierCol.setMinWidth(100);
        idCashierCol.setCellValueFactory(new PropertyValueFactory<Promo, String>("id_cashier"));

        TableColumn nameCol = new TableColumn("Cashier Name");
        nameCol.setMinWidth(200);
        nameCol.setCellValueFactory(new PropertyValueFactory<LaporanPromo, String>("name_cashier"));

        TableColumn totalCustCol = new TableColumn("Total Customers");
        totalCustCol.setMinWidth(150);
        totalCustCol.setCellValueFactory(new PropertyValueFactory<LaporanPromo, Integer>("total_customers"));

        tblLaporanCashier.getColumns().addAll(idCashierCol, nameCol, totalCustCol);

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
            File file = chooser.showSaveDialog(tblLaporanCashier.getScene().getWindow());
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

            Paragraph title = new Paragraph("Top Cashiers Report")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBold()
                    .setFontSize(18)
                    .setMarginBottom(20);
            doc.add(title);

            Table table = new Table(UnitValue.createPercentArray(new float[] {25, 50, 25})).useAllAvailableWidth();

            //Header Table
            for (int i = 0; i< tblLaporanCashier.getColumns().size(); i++) {
                TableColumn col = (TableColumn) tblLaporanCashier.getColumns().get(i);
                Cell headerCell = new Cell();
                Paragraph header = new Paragraph(col.getText());
                header.setTextAlignment(TextAlignment.CENTER);
                header.setBold();

                headerCell.add(header);
                table.addCell(headerCell);
            }

            //Table Data
            for (int i = 0; i< tblLaporanCashier.getItems().size(); i++) {
                LaporanCashier data = (LaporanCashier) tblLaporanCashier.getItems().get(i);

                // Data cashier id
                Paragraph nameParagraph = new Paragraph(String.valueOf(data.getId_cashier()));
                Cell nameCell = new Cell().add(nameParagraph);
                table.addCell(nameCell);

                // Data cashier name
                Paragraph startDateParagraph = new Paragraph(data.getName_cashier());
                Cell startDateCell = new Cell().add(startDateParagraph);
                table.addCell(startDateCell);

                // Data total customers
                Paragraph totalCustParagraph = new Paragraph(String.valueOf(data.getTotal_customers()));
                Cell totalCustCell = new Cell().add(totalCustParagraph);
                table.addCell(totalCustCell);
            }
            doc.add(table);
            doc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void exportToExcel(File file) {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet spreadsheet = workbook.createSheet("Top Cashiers Report");
        System.out.println(file.getAbsolutePath());

        FileOutputStream out = null;
        Connection con = null;

        try {
            con = ConnectionManager.getConnection();
            int rowid = 0;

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

            XSSFRow titleRow = spreadsheet.createRow(rowid++);
            XSSFCell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("Top Cashiers Report");
            titleCell.setCellStyle(titleStyle);

            spreadsheet.addMergedRegion(new CellRangeAddress(0, 0, 0, tblLaporanCashier.getColumns().size() - 1));

            //Export Header
            XSSFRow headerRow = spreadsheet.createRow(rowid++);
            Object[] headerArr = tblLaporanCashier.getColumns().toArray();

            int cellCounter = 0;
            for (Object obj : headerArr) {
                XSSFCell cell = headerRow.createCell(cellCounter++);
                cell.setCellValue(((TableColumn) obj).getText());
            }

            //Export Data
            LocalDate startDate = dpStart.getValue();
            LocalDate endDate = dpEnd.getValue();
            Map<String, Object[]> data = LaporanCashierDao.getAllArrayObject(con, startDate, endDate);
            Set<String> keyid = data.keySet();

            for (String key : keyid) {
                XSSFRow row = spreadsheet.createRow(rowid++);
                Object[] objectArr = data.get(key);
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
            Connection con = null;
            try {
                con = ConnectionManager.getConnection();
                listLaporanCashier = FXCollections.observableList(LaporanCashierDao.getAll(con, startDate, endDate));
                tblLaporanCashier.setItems(listLaporanCashier);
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
