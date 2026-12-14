package com.novel.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class GameController {

    @FXML private ImageView roomImageView;
    @FXML private Pane itemLayer;
    @FXML private VBox inventoryBox;
    @FXML private Label textArea;
    @FXML private Button btnLeft;
    @FXML private Button btnRight;
    @FXML private Button btnForward;
    @FXML private Button btnMenu;
    @FXML private StackPane pauseMenu;

    private int currentView = 0;

    @FXML
    public void initialize() {
        // Загружаем картинку для вида "прямо"
        Image doorImage = new Image(getClass().getResourceAsStream("/com/novel/images/door.png"));
        roomImageView.setImage(doorImage);

        // Делаем картинку на весь экран
        roomImageView.fitWidthProperty().bind(((AnchorPane) roomImageView.getParent()).widthProperty());
        roomImageView.fitHeightProperty().bind(((AnchorPane) roomImageView.getParent()).heightProperty());

        textArea.setText("Что происходит?..");
    }

    @FXML
    private void onLeft() {
        if (currentView == 0) {
            currentView = -1;
            textArea.setText("Вы повернули голову влево.");
        } else if (currentView == 1) {
            currentView = 0;
            textArea.setText("Вы смотрите прямо.");
        } else {
            textArea.setText("Вы уже смотрите влево.");
        }
    }

    @FXML
    private void onRight() {
        if (currentView == 0) {
            currentView = 1;
            textArea.setText("Вы повернули голову вправо.");
        } else if (currentView == -1) {
            currentView = 0;
            textArea.setText("Вы смотрите прямо.");
        } else {
            textArea.setText("Вы уже смотрите вправо.");
        }
    }

    @FXML
    private void onForward() {
        if (currentView == 0) {
            textArea.setText("Дверь с кодовым замком. Нужно ввести 4 цифры.");
        } else {
            textArea.setText("Перед вами нет двери.");
        }
    }

    // --- Меню паузы ---
    @FXML
    private void onOpenMenu() {
        pauseMenu.setVisible(true);
    }

    @FXML
    private void onResume() {
        pauseMenu.setVisible(false);
    }

    @FXML
    private void onOpenSettings() {
        // Запоминаем, что пришли из игры
        com.novel.util.SceneManager.setReturnToGame(true);
        com.novel.util.SceneManager.switchScene("/com/novel/settings.fxml", "Настройки");
    }

    @FXML
    private void onExitToMenu() {
        com.novel.util.SceneManager.switchScene("/com/novel/main-menu.fxml", "Новелла");
    }
}