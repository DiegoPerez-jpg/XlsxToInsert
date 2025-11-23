module com.mycompany.xmltoinserts {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    opens com.mycompany.xmltoinserts to javafx.fxml;
    opens com.mycompany.xmltoinserts.components to javafx.fxml;
    exports com.mycompany.xmltoinserts;
}
