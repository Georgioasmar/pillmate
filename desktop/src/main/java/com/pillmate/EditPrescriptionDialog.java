package com.pillmate;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class EditPrescriptionDialog {

    /**
     * @param p        the Prescription to edit
     * @param owner    parent window
     * @param onChange ran after save/delete to refresh UI
     */
    public static void show(Prescription p, Window owner, Runnable onChange) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    EditPrescriptionDialog.class.getResource("/com/pillmate/EditPrescriptionView.fxml")
            );
            Parent root = loader.load();

            // Initialize controller
            EditPrescriptionController ctrl = loader.getController();
            ctrl.setPrescription(p);
            ctrl.setRefreshCallback(onChange);

            // Show dialog
            Stage dialog = new Stage();
            dialog.setTitle("Edit Prescription");
            dialog.initModality(Modality.WINDOW_MODAL);
            dialog.initOwner(owner);
            dialog.setScene(new Scene(root));
            dialog.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
