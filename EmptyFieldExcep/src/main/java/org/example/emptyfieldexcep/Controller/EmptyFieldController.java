package org.example.emptyfieldexcep.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class EmptyFieldController {

    @FXML
    private Label lblMensaje;

    @FXML
    private TextField txtNombre;

    @FXML
    void onAction(ActionEvent event) {
        try {
            if (txtNombre.getText().isEmpty()) {
                throw new Exception("Campo vacio");
            }
            lblMensaje.setText("Hola " + txtNombre.getText());
            } catch (Exception e){
            lblMensaje.setText("Error: " + e.getMessage());
        }

    }

}
