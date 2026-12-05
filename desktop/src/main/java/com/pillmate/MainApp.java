package com.pillmate;

import javafx.application.Application;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        System.out.println("Starting PillMate...");

        try {
            AppNavigator.setStage(primaryStage);
            TrayManager.setupTray(primaryStage);
            AppNavigator.load("LoginView.fxml");

            System.out.println("Login view should be showing.");
        } catch (Exception e) {
            System.out.println("Failed to start application:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
