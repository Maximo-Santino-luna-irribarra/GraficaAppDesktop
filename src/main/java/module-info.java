module com.santino.appdegestion {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens com.santino.appdegestion to javafx.fxml;
    exports com.santino.appdegestion;
}
