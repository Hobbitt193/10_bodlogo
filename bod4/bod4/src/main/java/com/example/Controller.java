package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField ehniitoo;

    @FXML
    private TextField fourth;

    @FXML
    private Label result;

    @FXML
    private TextField second;

    @FXML
    private TextField third;

    @FXML
    private void click(ActionEvent event) {
        int a = Integer.parseInt(ehniitoo.getText());
    int b = Integer.parseInt(second.getText());
    int c = Integer.parseInt(third.getText());
    int d = Integer.parseInt(fourth.getText());

    StringBuilder sb = new StringBuilder();

    if (a % 3 == 0) {
        sb.append(a);
    }

    if (b % 3 == 0) {
        if (sb.length() > 0) sb.append(", ");
        sb.append(b);
    }

    if (c % 3 == 0) {
        if (sb.length() > 0) sb.append(", ");
        sb.append(c);
    }

    if (d % 3 == 0) {
        if (sb.length() > 0) sb.append(", ");
        sb.append(d);
    }

    result.setText(sb.toString());

    }

}
