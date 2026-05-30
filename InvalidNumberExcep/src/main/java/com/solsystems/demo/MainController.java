package com.solsystems.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label lblMessage;

    @FXML
    private TextField txtAge;

    @FXML
    void onVerify(){
        try{
            int age = Integer.parseInt(txtAge.getText());
            if (age<1 || age>100){
                throw new Exception();
            }
            lblMessage.setText("Correct age");
        }catch (Exception e){
            lblMessage.setText("Invalid age");
        }

    }

}
