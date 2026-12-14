package com.novel.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager {

    private static Stage primaryStage;

    public static void setPrimaryStage(Stage stage) {
        primaryStage = stage;
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Загружает FXML и заменяет сцену в главном окне.
     */
    public static void switchScene(String fxmlPath, String title) {
        // Внутри switchScene, в самом начале:
        if (fxmlPath.contains("main-menu") || fxmlPath.contains("game")) {
            returnToGame = false;
        }
        try {
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxmlPath));
            Parent root = loader.load();
            Scene scene = new Scene(root, 900, 600);

            // Подключаем общий CSS
            scene.getStylesheets().add(
                    SceneManager.class.getResource("/com/novel/styles.css").toExternalForm()
            );

            primaryStage.setTitle(title);
            primaryStage.setScene(scene);

            // --- Полноэкранный режим ---
            primaryStage.setFullScreen(true);
            primaryStage.setFullScreenExitHint(""); // убираем подсказку "Press ESC"
            primaryStage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH); // Esc не выходит

            // --- F11 переключает фуллскрин ---
            scene.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.F11) {
                    primaryStage.setFullScreen(!primaryStage.isFullScreen());
                }
            });

        } catch (IOException e) {
            throw new RuntimeException("Не удалось загрузить FXML: " + fxmlPath, e);
        }
    }
    private static boolean returnToGame = false;

    public static void setReturnToGame(boolean value) {
        returnToGame = value;
    }

    public static boolean isReturnToGame() {
        return returnToGame;
    }
}