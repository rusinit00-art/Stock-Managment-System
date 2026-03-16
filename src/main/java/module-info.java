module lk.ijse.electromart1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.base;
    requires net.sf.jasperreports.core;

    opens lk.ijse.electromart1.controller to javafx.fxml;
    opens lk.ijse.electromart1.dto;
    exports lk.ijse.electromart1.dto;
    exports lk.ijse.electromart1;
    exports lk.ijse.electromart1.controller;
    
}
