package com.solsystems.gradeaverage;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private Label lblResult;

    @FXML
    private TextField txt1;

    @FXML
    private TextField txt2;

    @FXML
    private TextField txt3;

    @FXML
    void onCalcular() {
        try {
            double g1 = Double.parseDouble(txt1.getText());
            double g2 = Double.parseDouble(txt2.getText());
            double g3 = Double.parseDouble(txt3.getText());
            if (g1 <0 || g2 <0 || g3 <0)
            {
                throw new
                        Exception("Negative numbers not allowed");
            }
            double average = (g1 + g2 + g3) /3 ;
            lblResult.setText("Average: " + average);
        }catch (NumberFormatException e){
            lblResult.setText("Enter numbers only");
        } catch (Exception e ){
            lblResult.setText(e.getMessage());
        }

    }

}
