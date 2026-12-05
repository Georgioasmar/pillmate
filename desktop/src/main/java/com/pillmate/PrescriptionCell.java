package com.pillmate;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.control.ListCell;
import javafx.geometry.Insets;

public class PrescriptionCell extends ListCell<Prescription> {
    private HBox content;
    private VBox infoBox;
    private Label nameLabel;
    private Label doctorLabel;
    private Button optionsButton;
    private final Runnable refreshCallback;

    public PrescriptionCell(Runnable refreshCallback) {
        this.refreshCallback = refreshCallback;

        nameLabel = new Label();
        nameLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        doctorLabel = new Label();
        doctorLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666;");

        infoBox = new VBox(nameLabel, doctorLabel);
        infoBox.setSpacing(2);

        optionsButton = new Button("⋮");
        optionsButton.setStyle("-fx-background-color: transparent; -fx-font-size: 20px; -fx-cursor: hand;");
        optionsButton.setVisible(false);

        optionsButton.setOnAction(e -> {
            EditPrescriptionDialog.show(getItem(), getScene().getWindow(), refreshCallback);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        content = new HBox(infoBox, spacer, optionsButton);
        content.setSpacing(10);
        content.setPadding(new Insets(8));

        setOnMouseEntered(e -> optionsButton.setVisible(true));
        setOnMouseExited(e -> optionsButton.setVisible(false));
    }

    @Override
    protected void updateItem(Prescription p, boolean empty) {
        super.updateItem(p, empty);
        if (empty || p == null) {
            setText(null);
            setGraphic(null);
        } else {
            nameLabel.setText(p.getName());
            doctorLabel.setText("Dr. " + p.getDoctor());
            setGraphic(content);
        }
    }
}
