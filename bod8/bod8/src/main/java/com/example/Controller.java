package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private Label hariu;

    @FXML
    private TextField useg;

    @FXML
    private void button(ActionEvent event) {

        String inputWord = useg.getText().trim();

        // 2. Хоосон биш байгаа эсэхийг шалгах
        if (!inputWord.isEmpty()) {
            // 3. Текстийг том үсэг рүү хөрвүүлэх
            String upperCaseWord = inputWord.toUpperCase();

            // 4. Үр дүнг Label дээр харуулах
            // Өмнөх шиг давхардахаас сэргийлж зөвхөн утгыг нь эсвэл зай аваад залгана
            hariu.setText(" " + upperCaseWord);
        } else {
            hariu.setText(" Үсэг оруулна уу!");
        }
    }

}
