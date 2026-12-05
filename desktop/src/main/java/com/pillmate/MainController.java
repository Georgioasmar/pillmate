package com.pillmate;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Start the background reminder scheduler
        System.out.println("MainController initialized");
        ReminderScheduler.start(PrescriptionsRepository.getAll());
    }

    @FXML
    private void goToMedications() {
        AppNavigator.load("MedicationsView.fxml");
    }

    @FXML
    private void goToPrescriptions() {
        AppNavigator.load("PrescriptionsView.fxml");
    }

    @FXML
    private void goToReminders() {
        AppNavigator.load("RemindersView.fxml");
    }

    @FXML
    private void handleLogout() {
        AppNavigator.load("LoginView.fxml");
    }
}
