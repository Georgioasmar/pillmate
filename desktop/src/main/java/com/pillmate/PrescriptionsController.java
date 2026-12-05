package com.pillmate;

import com.pillmate.data.DataManagerFactory;
import javafx.application.Platform;
import javafx.scene.control.SelectionMode;
import com.pillmate.PrescriptionCell;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Collections;




public class PrescriptionsController {

    @FXML
    private ListView<Prescription> prescriptionList;



    private final PrescriptionService service = new PrescriptionService();

    @FXML
    private void initialize() {
        // Pass your refresh method into each cell so deletes trigger it:
        prescriptionList.setCellFactory(lv ->
                new PrescriptionCell(this::refreshPrescriptions)
        );

        // Keep single-selection if you want:
        prescriptionList.getSelectionModel()
                .setSelectionMode(SelectionMode.SINGLE);

        // Do the very first load:
        refreshPrescriptions();
    }


    private void refreshPrescriptions() {
        PrescriptionService service = new PrescriptionService();
        service.getAll().thenAccept(list ->
                Platform.runLater(() -> {
                    // 1) Update your local cache
                    var localList = DataManagerFactory.get().getAllPrescriptions();
                    localList.clear();
                    localList.addAll(list);


                    Collections.reverse(list);

                    // 2) Refresh the ListView
                    prescriptionList.getItems().setAll(list);
                })
        );
    }


    @FXML
    private void handleNewPrescription() {
        try {
            // 1. Load and show the Add dialog
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/pillmate/AddPrescriptionView.fxml")
            );
            Parent root = loader.load();
            Stage dialog = new Stage();
            dialog.initOwner(prescriptionList.getScene().getWindow());
            dialog.setTitle("Add Prescription");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();  // blocks until Add or Cancel

            // 2. Fetch the up-to-date list from the backend
            service.getAll().thenAccept(serverList ->
                    Platform.runLater(() -> {
                        // 3. Sync local DataManager
                        List<Prescription> localList = DataManagerFactory.get().getAllPrescriptions();
                        localList.clear();
                        localList.addAll(serverList);

                        // 4. Restart reminders
                        ReminderScheduler.stop();
                        ReminderScheduler.start(localList);

                        // 5. Refresh UI
                        refreshPrescriptions();
                    })
            );
        } catch (IOException e) {
            showAlert("Unable to open Add dialog:\n" + e.getMessage());
        }
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }



}
