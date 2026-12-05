package com.pillmate;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;
import java.util.concurrent.CompletableFuture;
import javafx.application.Platform;

/**
 * Dialog for editing or deleting a Medication.
 */
public class EditMedicationDialog {

    private static final MedicationApiClient apiClient = new MedicationApiClient();

    /**
     * Shows the edit dialog. If the user cancels (userData == null), deletes the medication.
     * Otherwise, updates it on the server.
     * @param medication The original medication to edit.
     * @param owner The owner window.
     * @param onChange Runnable to refresh UI after change.
     */
    public static void show(Medication medication, Window owner, Runnable onChange) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    EditMedicationDialog.class.getResource("EditMedicationView.fxml")
            );
            Parent root = loader.load();
            EditMedicationController controller = loader.getController();
            controller.setMedication(medication);

            Stage dialog = new Stage();
            dialog.initOwner(owner);
            dialog.initModality(Modality.WINDOW_MODAL);
            dialog.setTitle("Edit Medication");
            dialog.setScene(new Scene(root));
            dialog.showAndWait();

            Object result = dialog.getUserData();
            if (result == null) {
                // User chose to delete
                CompletableFuture<Void> deletion = apiClient.delete(medication.getId());
                deletion.thenRun(() -> Platform.runLater(() -> {
                    if (onChange != null) onChange.run();
                }));
            } else if (result instanceof Medication updatedMed) {
                // User saved changes
                CompletableFuture<Void> update = apiClient.update(updatedMed);
                update.thenRun(() -> Platform.runLater(() -> {
                    if (onChange != null) onChange.run();
                }));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
