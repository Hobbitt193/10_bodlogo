package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private Label hariu;

    @FXML
    private TextField zereg;

    @FXML
    void dar(ActionEvent event) {
        int n = Integer.parseInt(zereg.getText());

        long result = 1;

        for (int i = 0; i < n; i++) {
            result *= 2;
        }

        hariu.setText(String.valueOf(result));

    }

}
