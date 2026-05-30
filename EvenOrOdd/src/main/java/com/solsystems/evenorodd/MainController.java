package com.solsystems.evenorodd;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label lblResult;

    @FXML
    private TextField txtNumber;

    @FXML
    void onNumber() {
        try {
            int number = Integer.parseInt(txtNumber.getText());

            if (number % 2 == 0){
                lblResult.setText("Even number");
            }else{
                lblResult.setText("Odd number");
            }
        }catch (NumberFormatException e){
            lblResult.setText("Enter numbers only");
        }

    }

}
