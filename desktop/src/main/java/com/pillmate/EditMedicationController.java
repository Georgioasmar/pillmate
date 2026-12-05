package com.pillmate;

import com.pillmate.data.DataManagerFactory;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

public class EditMedicationController {

    @FXML private TextField nameField;
    @FXML private TextField dosageField;
    @FXML private ComboBox<String> formComboBox;
    @FXML private TextArea descriptionArea;
    @FXML private TextField stockField;
    @FXML private TextField minQtyField;
    @FXML private Label imagePathLabel;

    private Medication originalMedication;

    public void setMedication(Medication medication) {
        this.originalMedication = medication;
        // pre‐fill UI...
        nameField.setText(medication.getName());
        dosageField.setText(medication.getDosage());
        formComboBox.getItems().addAll("Tablet","Syrup","Capsule","Injection","Drop");
        formComboBox.setValue(medication.getForm());
        descriptionArea.setText(medication.getDescription());
        stockField.setText(String.valueOf(medication.getStockQuantity()));
        minQtyField.setText(String.valueOf(medication.getMinQuantity()));
        imagePathLabel.setText(
                medication.getImagePath()!=null
                        ? medication.getImagePath()
                        : "No image selected"
        );
    }

    @FXML
    private void handleSave() {
        // write back into the object
        originalMedication.setName(nameField.getText());
        originalMedication.setDosage(dosageField.getText());
        originalMedication.setForm(formComboBox.getValue());
        originalMedication.setDescription(descriptionArea.getText());
        originalMedication.setStockQuantity(parseIntSafe(stockField.getText()));
        originalMedication.setMinQuantity(parseIntSafe(minQtyField.getText()));
        String img = imagePathLabel.getText();
        originalMedication.setImagePath(
                "No image selected".equals(img) ? null : img
        );

        // Persist the update
        DataManagerFactory.get().updateMedication(originalMedication);
        closeDialog(originalMedication);
    }

    @FXML
    private void handleDelete() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to delete this medication?",
                ButtonType.OK, ButtonType.CANCEL);
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.OK) {
                DataManagerFactory.get().removeMedication(originalMedication);
                closeDialog(null);
            }
        });
    }

    @FXML
    private void handleChooseImage() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Select Image");
        File file = chooser.showOpenDialog(null);
        if (file!=null) imagePathLabel.setText(file.getAbsolutePath());
    }

    private int parseIntSafe(String v) {
        try { return Integer.parseInt(v); }
        catch (Exception e) { return 0; }
    }

    private void closeDialog(Object result) {
        Stage st = (Stage) nameField.getScene().getWindow();
        st.setUserData(result);
        st.close();
    }
}
