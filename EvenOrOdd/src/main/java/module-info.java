module com.solsystems.evenorodd {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.solsystems.evenorodd to javafx.fxml;
    exports com.solsystems.evenorodd;
}