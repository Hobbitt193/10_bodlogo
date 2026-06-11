package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField a;

    @FXML
    private Label s;

    @FXML
    private Label v;

    @FXML
    private void onDar(ActionEvent event) {
        int a = Integer.parseInt(this.a.getText());
        int volume = a * a * a;
        int surface = 6 * a * a;
        v.setText(String.valueOf(volume));
        s.setText(String.valueOf(surface));
    }     
    

}