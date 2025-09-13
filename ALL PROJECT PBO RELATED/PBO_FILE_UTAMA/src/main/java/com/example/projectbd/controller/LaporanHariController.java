package com.example.projectbd.controller;

import com.example.projectbd.beans.LaporanHariTerlaris;
import com.example.projectbd.beans.LaporanPromo;
import com.example.projectbd.beans.Promo;
import com.example.projectbd.DAO.LaporanHariDao;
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

public class LaporanHariController implements Initializable {
    @FXML
    private TableView tblLaporanHari;

    @FXML
    private Button btnExport;

    @FXML
    private Button btnBack;

    @FXML
    private DatePicker dpStart;
    @FXML
    private DatePicker dpEnd;


    @FXML
    private Pane frmPane;
    private ObservableList<LaporanHariTerlaris> listLaporanHari;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Initialize function");

        listLaporanHari = FXCollections.observableArrayList();
        tblLaporanHari.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);

        // Buat kosongin dari tabel default
        tblLaporanHari.getColumns().clear();

        // Inisialisasi kolom
        TableColumn dayCol = new TableColumn("Day");
        dayCol.setMinWidth(200);
        dayCol.setCellValueFactory(new PropertyValueFactory<Promo, String>("day"));

        TableColumn avgSalesCol = new TableColumn("Average Sales");
        avgSalesCol.setMinWidth(150);
        avgSalesCol.setCellValueFactory(new PropertyValueFactory<LaporanPromo, Integer>("average_sales"));

        tblLaporanHari.getColumns().addAll(dayCol, avgSalesCol);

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
            File file = chooser.showSaveDialog(tblLaporanHari.getScene().getWindow());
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

            Paragraph title = new Paragraph("Best Selling Day Report")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBold()
                    .setFontSize(18)
                    .setMarginBottom(20);
            doc.add(title);

            Table table = new Table(UnitValue.createPercentArray(new float[] {70, 30})).useAllAvailableWidth();

            for (int i = 0; i< tblLaporanHari.getColumns().size(); i++) {
                TableColumn col = (TableColumn) tblLaporanHari.getColumns().get(i);
                Cell headerCell = new Cell();
                Paragraph header = new Paragraph(col.getText());
                header.setTextAlignment(TextAlignment.CENTER);
                header.setBold();

                headerCell.add(header);
                table.addCell(headerCell);
            }

            //Table Data
            for (int i = 0; i< tblLaporanHari.getItems().size(); i++) {
                LaporanHariTerlaris data = (LaporanHariTerlaris) tblLaporanHari.getItems().get(i);

                // Data day
                Paragraph dayParagraph = new Paragraph(data.getDay());
                Cell startDateCell = new Cell().add(dayParagraph);
                table.addCell(startDateCell);

                // Data avergae sales
                Paragraph avgSalesParagraph = new Paragraph(String.valueOf(data.getAverage_sales()));
                Cell avgSalesCell = new Cell().add(avgSalesParagraph);
                table.addCell(avgSalesCell);
            }
            doc.add(table);
            doc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void exportToExcel(File file) {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet spreadsheet = workbook.createSheet("Best Selling Day Report");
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
            titleCell.setCellValue("Best Selling Day Report");
            titleCell.setCellStyle(titleStyle);

            spreadsheet.addMergedRegion(new CellRangeAddress(0, 0, 0, tblLaporanHari.getColumns().size() - 1));

            //Export Header
            XSSFRow headerRow = spreadsheet.createRow(rowid++);
            Object[] headerArr = tblLaporanHari.getColumns().toArray();

            int cellCounter = 0;
            for (Object obj : headerArr) {
                XSSFCell cell = headerRow.createCell(cellCounter++);
                cell.setCellValue(((TableColumn) obj).getText());
            }

            //Export Data
            LocalDate startDate = dpStart.getValue();
            LocalDate endDate = dpEnd.getValue();
            Map<String, Object[]> data = LaporanHariDao.getAllArrayObject(con,startDate,endDate);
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
                listLaporanHari = FXCollections.observableList(LaporanHariDao.getAll(con,startDate,endDate));
                tblLaporanHari.setItems(listLaporanHari);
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