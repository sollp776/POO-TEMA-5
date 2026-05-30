package com.solsystems.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label lblMensaje;

    @FXML
    private PasswordField txtPass;

    @FXML
    private TextField txtUser;

    @FXML
    void onEnter() {
        try {
            if (txtUser.getText().equals("Sol") && txtPass.getText().equals("235")) {
                lblMensaje.setText("Welcome");
            } else {
                throw new Exception();

            }
        }catch (Exception e){
            lblMensaje.setText("Incorrect data");
        }

    }
}

