package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField ehnitoo;

    @FXML
    private Label hariu;
    

    @FXML
    private TextField hoyrdahitoo;

    @FXML
    void button(ActionEvent event) {
        try {
            // 1. Текст талбараас тоонуудыг уншиж авах
            int a = Integer.parseInt(ehnitoo.getText().trim());
            int b = Integer.parseInt(hoyrdahitoo.getText().trim());

            // 2. ХИЕХ-ийг тооцоолох
            int gcd = findGCD(a, b);

            // 3. Үр дүнг Label дээр харуулах
            hariu.setText("" + gcd);
            
        } catch (NumberFormatException e) {
            // Хэрэв хэрэглэгч тоо биш зүйл оруулбал алдаа заах
            hariu.setText("Зөвхөн бүхэл тоо оруулна уу!");
        }
    }

    // Евклидийн алгоритмаар ХИЕХ олох туслах функц
    private int findGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    

    

}

