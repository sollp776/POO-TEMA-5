module org.example.emptyfieldexcep {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.emptyfieldexcep to javafx.fxml;
    exports org.example.emptyfieldexcep;
    exports org.example.emptyfieldexcep.Controller;
    opens org.example.emptyfieldexcep.Controller to javafx.fxml;
}