package com.pillmate;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.geometry.Insets;

public class MedicationCell extends ListCell<Medication> {
    private HBox content;
    private VBox infoBox;
    private Label nameLabel;
    private Label dosageLabel;
    private Button optionsButton;

    private final Runnable refreshCallback;

    public MedicationCell(Runnable refreshCallback) {
        this.refreshCallback = refreshCallback;

        nameLabel = new Label();
        nameLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        dosageLabel = new Label();
        dosageLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");

        infoBox = new VBox(nameLabel, dosageLabel);
        infoBox.setSpacing(2);

        optionsButton = new Button("⋮");
        optionsButton.setStyle("-fx-background-color: transparent; -fx-font-size: 30px; -fx-text-fill: #000;");
        optionsButton.setVisible(false);

        // Button action to open edit popup
        optionsButton.setOnAction(e -> {
            EditMedicationDialog.show(getItem(), getScene().getWindow(), refreshCallback);
        });


        content = new HBox(infoBox, new Region(), optionsButton);
        HBox.setHgrow(content.getChildren().get(1), Priority.ALWAYS); // spacer
        content.setPadding(new Insets(8));
        content.setSpacing(10);

        this.setOnMouseEntered(e -> optionsButton.setVisible(true));
        this.setOnMouseExited(e -> optionsButton.setVisible(false));
    }

    @Override
    protected void updateItem(Medication med, boolean empty) {
        super.updateItem(med, empty);

        if (empty || med == null) {
            setText(null);
            setGraphic(null);
        } else {
            nameLabel.setText(med.getName());
            dosageLabel.setText(med.getDosage() + " • " + med.getForm());
            setGraphic(content);
        }
    }
}
