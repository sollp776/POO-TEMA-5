module com.solsystems.demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.solsystems.demo to javafx.fxml;
    exports com.solsystems.demo;
}