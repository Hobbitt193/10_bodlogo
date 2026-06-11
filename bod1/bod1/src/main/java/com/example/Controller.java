package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private Label awe;

    @FXML
    private TextField az;

    @FXML
    private Label wea;

    @FXML
    private TextField za;

    @FXML
    private void darah(ActionEvent event) {
        double a = Double.parseDouble(az.getText());
        double b = Double.parseDouble(za.getText());

        double arithmetic = (a + b) / 2;
        double geometric = Math.sqrt(a * b);

        awe.setText(String.format("%.2f", arithmetic));
        wea.setText(String.format("%.2f", geometric));
    }

}
