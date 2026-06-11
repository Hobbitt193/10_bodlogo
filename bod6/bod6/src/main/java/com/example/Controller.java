package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private Label hariu;

    @FXML
    private TextField naturaltoo;

    @FXML
    void dar(ActionEvent event) {
        int n = Integer.parseInt(naturaltoo.getText());

        int sum = 0;

        while (n > 0) {
            sum += n % 10; // сүүлийн цифр
            n /= 10;       // сүүлийн цифрийг хасах
        }

        hariu.setText(String.valueOf(sum));

    }

}
