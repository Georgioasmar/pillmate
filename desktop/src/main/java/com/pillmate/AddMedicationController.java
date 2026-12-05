package com.pillmate;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.stage.FileChooser;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.io.File;

public class AddMedicationController {
    @FXML private TextField nameField;
    @FXML private TextField dosageField;
    @FXML private ComboBox<String> formComboBox;
    @FXML private TextArea descriptionArea;
    @FXML private Label imagePathLabel;
    @FXML private TextField stockField;
    @FXML private TextField minQtyField;


    @FXML
    private void handleChooseImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Medication Image");
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            imagePathLabel.setText(file.getAbsolutePath());
        }
    }

    @FXML
    private void initialize() {
        formComboBox.getItems().addAll("Tablet", "Syrup", "Capsule", "Injection", "Drop");
    }



    @FXML
    private void handleSave() {
        String name = nameField.getText();
        String dosage = dosageField.getText();
        String form = formComboBox.getValue();
        String description = descriptionArea.getText();
        String imagePath = imagePathLabel.getText().equals("No image selected") ? null : imagePathLabel.getText();

        int stockQty = parseIntSafe(stockField.getText());
        int minQty = parseIntSafe(minQtyField.getText());

        Medication newMedication = new Medication(name, dosage, form, description, imagePath, stockQty, minQty);

        Stage stage = (Stage) nameField.getScene().getWindow();
        stage.setUserData(newMedication);
        stage.close();
    }

    private int parseIntSafe(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

}
