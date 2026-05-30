module com.solsystems.gradeaverage {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.solsystems.gradeaverage to javafx.fxml;
    exports com.solsystems.gradeaverage;
}