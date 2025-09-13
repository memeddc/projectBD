package com.example.projectbd.controller;

import com.example.projectbd.DAO.LaporanKategoriDao;
import com.example.projectbd.beans.CategorySales;
import com.example.projectbd.utils.ConnectionManager;
import com.itextpdf.io.exceptions.IOException;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.itextpdf.layout.Document;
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
import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;
public class LaporanKategoriController implements Initializable {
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
    private TableView<CategorySales> tblData;

    private ObservableList<CategorySales> data;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        data = FXCollections.observableArrayList();

        //Init columns
        tblData.getColumns().clear();
        TableColumn nameCol = new TableColumn("Category Name");
        nameCol.setPrefWidth(200);
        nameCol.setCellValueFactory(new PropertyValueFactory<CategorySales, String>("categoryName"));

        TableColumn poinCol = new TableColumn("Quantity");
        poinCol.setPrefWidth(150);
        poinCol.setCellValueFactory(new PropertyValueFactory<CategorySales, Integer>("jumlahPembelian"));

        tblData.getColumns().addAll(nameCol, poinCol);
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
            File file = chooser.showSaveDialog(tblData.getScene().getWindow());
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

            // Title
            Paragraph titleDoc = new Paragraph("Top Categories Sales");
            titleDoc.setTextAlignment(TextAlignment.CENTER);
            titleDoc.setBold();
            titleDoc.setFontSize(16);

            doc.add(titleDoc);

            Table table = new Table(UnitValue.createPercentArray(new float[] {50, 30, 20})).useAllAvailableWidth();

            Cell emptyCell = new Cell(1, 1);
            emptyCell.setBorder(Border.NO_BORDER);

            //Header Table
            for (int i = 0; i< tblData.getColumns().size(); i++) {
                TableColumn col = tblData.getColumns().get(i);
                Cell headerCell = new Cell();
                Paragraph title = new Paragraph(col.getText());
                title.setTextAlignment(TextAlignment.CENTER);
                title.setBold();

                headerCell.add(title);
                table.addCell(headerCell);
            }
            table.addCell(emptyCell);

            //Table Data
            for (int i = 0; i< tblData.getItems().size(); i++) {
                CategorySales data = tblData.getItems().get(i);

                //Data nama
                Paragraph nameParagraph = new Paragraph(data.getCategoryName());
                nameParagraph.setTextAlignment(TextAlignment.CENTER);
                Cell nameCell = new Cell().add(nameParagraph);
                table.addCell(nameCell);

                //Data jml
                Paragraph jmlParagraph = new Paragraph(String.valueOf(data.getJumlahPembelian()));
                jmlParagraph.setTextAlignment(TextAlignment.CENTER);
                Cell jmlCell = new Cell().add(jmlParagraph);
                table.addCell(jmlCell);

                //3rd empty cell
                table.addCell(emptyCell);
            }

            doc.add(table);
            doc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void exportToExcel(File file) {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet spreadsheet = workbook.createSheet("Top Categories Sales");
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
            titleCell.setCellValue("Top Categories Sales");
            titleCell.setCellStyle(titleStyle);

            spreadsheet.addMergedRegion(new CellRangeAddress(0, 0, 0, tblData.getColumns().size() - 1));

            //Export Header
            XSSFRow headerRow = spreadsheet.createRow(rowid++);
            Object[] headerArr = tblData.getColumns().toArray();

            int cellCounter = 0;
            for (Object obj : headerArr) {
                XSSFCell cell = headerRow.createCell(cellCounter++);
                cell.setCellValue(((TableColumn) obj).getText());
            }

            //Export Data
            LocalDate startDate = dpStart.getValue();
            LocalDate endDate = dpEnd.getValue();
            Map<String, Object[]> data = LaporanKategoriDao.getAllArrayObject(con, startDate, endDate);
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
        } catch (IOException | java.io.IOException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionManager.closeConnection(con);
            try {
                if (out != null) {
                    out.close();
                }
            } catch (IOException | java.io.IOException e) {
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
            Connection connection = null;
            try {
                connection = ConnectionManager.getConnection();
                data = FXCollections.observableArrayList(LaporanKategoriDao.getAll(connection, startDate, endDate));
                tblData.setItems(data);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            } finally {
                ConnectionManager.closeConnection(connection);
            }
        } else {
            alert.setHeaderText(null);
            alert.setContentText("Please select both start and end dates.");
            alert.showAndWait();
        }
    }


    @FXML
    public void back(ActionEvent event) throws java.io.IOException {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/projectbd/fxml/MenuLaporan.fxml"));
        Scene scene = new Scene(root);
        stage.setTitle("Report Menu");
        stage.setScene(scene);
        stage.show();
    }
}