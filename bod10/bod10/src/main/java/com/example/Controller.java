package com.example;

import java.util.Arrays;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    // ComboBox-ийн төрлийг String болгож тохируулав
    @FXML
    private ComboBox<String> combo;

    @FXML
    private Label hariu;

    @FXML
    private TextField shinetoo;

    // Программ асах үед ComboBox дотор сонголтуудыг оруулах хэсэг
    @FXML
    public void initialize() {
        ObservableList<String> options = FXCollections.observableArrayList(
            "Тооны цифрүүдийг буурахаар эрэмбэлнэ",
            "Тооны цифрүүдийг өсөхөөр эрэмбэлнэ"
        );
        combo.setItems(options);
        combo.getSelectionModel().selectFirst(); // Анхны утгаар 'буурахаар' сонголтыг идэвхжүүлнэ
    }

    @FXML
    void click(ActionEvent event) {
        // Хэрэглэгчийн оруулсан текстийг авах
        String input = shinetoo.getText().trim();
        
        // Оруулсан утга хоосон эсвэл тоо мөн эсэхийг шалгах (Validation)
        if (input.isEmpty() || !input.matches("\\d+")) {
            hariu.setText("Алдаа: Зөвхөн натурал тоо оруулна уу!");
            return;
        }

        // Текстийг цифр бүрээр нь тэмдэгтийн (char) массив болгон хуваах
        char[] digits = input.toCharArray();
        
        // Цифрүүдийг өсөх дарааллаар эрэмбэлэх
        Arrays.sort(digits);
        
        // ComboBox-оос аль горим сонгогдсоныг шалгах
        String selectedMode = combo.getValue();
        
        if (selectedMode.equals("Тооны цифрүүдийг буурахаар эрэмбэлнэ")) {
            // Массивыг ухрааж (буурахаар) шинэ текст үүсгэх
            StringBuilder reversed = new StringBuilder();
            for (int i = digits.length - 1; i >= 0; i--) {
                reversed.append(digits[i]);
            }
            hariu.setText("Хариу: " + reversed.toString());
        } else {
            // Өсөхөөр эрэмбэлэгдсэн массивыг шууд текст болгох
            String sortedStr = new String(digits);
            hariu.setText("Хариу: " + sortedStr);
        }
    }
}
