package com.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.text.Font;

public class Controller {

    // ComboBox-ийн төрлийг Integer болгож өөрчлөв
    @FXML
    private ComboBox<Integer> combo;

    @FXML
    private Label hariu;

    // Программ асах үед ComboBox-ийг 1-10 тоогоор дүүргэх хэсэг
    @FXML
    public void initialize() {
        ObservableList<Integer> list = FXCollections.observableArrayList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        combo.setItems(list);
        combo.getSelectionModel().selectFirst(); // Анхны утгаар 1-ийг сонгоно
        
        // Зай авалтуудыг жигд харуулахын тулд Monospaced фонт ашиглана
        hariu.setFont(Font.font("Monospaced", 14));
    }

    @FXML
    void button(ActionEvent event) {
        // Сонгогдсон N тоог авах
        Integer nValue = combo.getValue();
        if (nValue == null) return;
        
        int n = nValue;
        int[][] matrix = new int[n][n];
        
        // Спираль хэлбэрээр дүүргэх алгоритм
        int value = 1;
        int top = 0, bottom = n - 1;
        int left = 0, right = n - 1;
        
        while (value <= n * n) {
            // Зүүнээс баруун руу
            for (int i = left; i <= right && value <= n * n; i++) {
                matrix[top][i] = value++;
            }
            top++;
            
            // Дээдээс доош
            for (int i = top; i <= bottom && value <= n * n; i++) {
                matrix[i][right] = value++;
            }
            right--;
            
            // Баруунаас зүүн рүү
            for (int i = right; i >= left && value <= n * n; i--) {
                matrix[bottom][i] = value++;
            }
            bottom--;
            
            // Доороос дээш
            for (int i = bottom; i >= top && value <= n * n; i--) {
                matrix[i][left] = value++;
            }
            left++;
        }
        
        // Үр дүнг текстийн хэлбэрт шилжүүлэн форматлах
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Жишээн дээрх шиг урдаа, хойноо 2 зайтай (нийт 5 зай эзлэх) хэлбэрт оруулах
                // "%2d  " гэдэг нь тоог 2 оронтой зай авч хэвлээд ард нь 2 хоосон зай залгана.
                // Ингэснээр 1 оронтой тооны урд 1 зай, ард 2 зай авч нийт жишээний загварт хүрнэ.
                sb.append(String.format(" %2d ", matrix[i][j]));
            }
            sb.append("\n"); // Дараагийн мөр рүү шилжих
        }
        
        // Үр дүнг Label дээр харуулах
        hariu.setText(sb.toString());
    }
}
