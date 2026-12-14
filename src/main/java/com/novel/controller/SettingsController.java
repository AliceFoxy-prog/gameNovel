package com.novel.controller;

import com.novel.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Slider;

public class SettingsController {

    @FXML private Slider musicSlider;
    @FXML private Slider sfxSlider;
    @FXML private ChoiceBox<String> textSpeedBox;

    @FXML
    private void initialize() {
        // Заполняем выпадающий список вариантами скорости текста
        textSpeedBox.getItems().addAll("Медленно", "Обычно", "Быстро");
        textSpeedBox.setValue("Обычно");
    }

    @FXML
    private void onApply() {
        // Позже: тут будет сохранение настроек в файл
        System.out.println("Музыка: " + musicSlider.getValue());
        System.out.println("Звуки: "  + sfxSlider.getValue());
        System.out.println("Скорость текста: " + textSpeedBox.getValue());

        // Можно добавить всплывающее окошко, что настройки сохранены
        System.out.println("Настройки применены!");
    }

    @FXML
    private void onBack() {
        if (com.novel.util.SceneManager.isReturnToGame()) {
            com.novel.util.SceneManager.setReturnToGame(false);
            com.novel.util.SceneManager.switchScene("/com/novel/game.fxml", "Комната 1");
        } else {
            com.novel.util.SceneManager.switchScene("/com/novel/main-menu.fxml", "Новелла");
        }
    }
}