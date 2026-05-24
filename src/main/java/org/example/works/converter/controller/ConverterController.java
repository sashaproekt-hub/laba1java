package org.example.works.converter.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.example.works.converter.model.ConverterModel;

public class ConverterController {

    @FXML
    private TextField inputField;

    @FXML
    private ComboBox<String> fromUnitCombo;

    @FXML
    private ComboBox<String> toUnitCombo;

    @FXML
    private Label resultLabel;

    @FXML
    private Label errorLabel;

    @FXML
    private Label successCountLabel;

    @FXML
    private Label errorCountLabel;

    private ConverterModel model;

    private int successCount = 0;
    private int errorCount = 0;

    @FXML
    public void initialize() {
        model = new ConverterModel();

        fromUnitCombo.getItems().addAll("Масштаб (1:1000)", "Расстояние (км)", "Пиксели");
        toUnitCombo.getItems().addAll("Масштаб (1:1000)", "Расстояние (км)", "Пиксели");

        fromUnitCombo.getSelectionModel().select(0);
        toUnitCombo.getSelectionModel().select(1);

        errorLabel.setText("");
    }

    @FXML
    private void handleConvert() {
        errorLabel.setText("");

        try {
            String inputText = inputField.getText().trim();
            if (inputText.isEmpty()) {
                errorLabel.setText("Введите число!");
                errorCount++;
                errorCountLabel.setText("Ошибок: "+ errorCount);
                return;
            }

            double value = Double.parseDouble(inputText);
            if (value < 0) {
                errorLabel.setText("Число не может быть отрицательным!");
                errorCount++;
                errorCountLabel.setText("Ошибок: "+ errorCount);
                return;
            }

            String fromUnit = getUnitCode(fromUnitCombo.getValue());
            String toUnit = getUnitCode(toUnitCombo.getValue());

            if (fromUnit == null || toUnit == null) {
                errorLabel.setText("Выберите единицы измерения!");
                errorCount++;
                errorCountLabel.setText("Ошибок: "+ errorCount);
                return;
            }

            double result = model.convert(value, fromUnit, toUnit);
            successCount++;
            successCountLabel.setText("Успешных конвертаций: "+ successCount);
            resultLabel.setText(String.format("Результат: %.4f", result));

        } catch (NumberFormatException e) {
            errorLabel.setText("Ошибка: введите корректное число!");
            errorCount++;
            errorCountLabel.setText("Ошибок: "+ errorCount);
        } catch (IllegalArgumentException e) {
            errorLabel.setText("Ошибка: " + e.getMessage());
            errorCount++;
            errorCountLabel.setText("Ошибок: "+ errorCount);
        }
    }

    private String getUnitCode(String displayName) {
        if (displayName == null) return null;
        if (displayName.startsWith("Масштаб")) return "scale";
        if (displayName.startsWith("Расстояние")) return "distance";
        if (displayName.startsWith("Пиксели")) return "pixel";
        return null;
    }
}