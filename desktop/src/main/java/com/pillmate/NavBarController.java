package com.pillmate;

import javafx.fxml.FXML;

public class NavBarController {

    @FXML
    private void goHome() {
        AppNavigator.load("MainView.fxml");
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
