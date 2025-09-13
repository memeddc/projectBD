module com.example.projectbd {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires kernel;
    requires layout;
    requires io;
    requires org.apache.poi.ooxml;
    requires itextpdf;


    exports com.example.projectbd.controller to javafx.fxml;

    opens com.example.projectbd to javafx.fxml;
    opens com.example.projectbd.controller to javafx.fxml;
    opens com.example.projectbd.beans to javafx.base;
    exports com.example.projectbd;
    exports com.example.projectbd.beans;
}