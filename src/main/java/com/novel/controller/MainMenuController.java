package com.novel.controller;

import com.novel.util.SceneManager;
import javafx.application.Platform;
import javafx.fxml.FXML;

public class MainMenuController {

    @FXML
    private void onStartGame() {
        SceneManager.switchScene("/com/novel/game.fxml", "Комната 1");
    }

    @FXML
    private void onLoadGame() {
        // Позже: окно со списком сохранений
        System.out.println("Загрузить игру (заглушка)");
    }

    @FXML
    private void onOpenSettings() {
        SceneManager.switchScene("/com/novel/settings.fxml", "Настройки");
    }

    @FXML
    private void onExit() {
        Platform.exit();
    }
}