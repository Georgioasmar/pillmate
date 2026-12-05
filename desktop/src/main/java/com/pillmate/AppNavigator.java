package com.pillmate;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AppNavigator {
    private static Stage primaryStage;

    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    // ✅ Add this method so you can call AppNavigator.getStage()
    public static Stage getStage() {
        return primaryStage;
    }

    public static void load(String fxml) {
        try {
            System.out.println("Loading FXML: " + fxml);
            Parent root = FXMLLoader.load(AppNavigator.class.getResource("/com/pillmate/" + fxml));
            primaryStage.setScene(new Scene(root, 600, 400));
            primaryStage.setTitle("PillMate");
            primaryStage.show();
            System.out.println("Scene set and window shown.");
        } catch (Exception e) {
            System.out.println("Failed to load FXML: " + fxml);
            e.printStackTrace();
        }
    }
}
