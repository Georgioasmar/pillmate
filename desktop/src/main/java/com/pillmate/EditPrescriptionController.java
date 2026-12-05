package com.pillmate;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EditPrescriptionController {
    private Prescription prescription;
    private final PrescriptionService service = new PrescriptionService();
    private final List<ReminderTimeSlot> timeSlots = new ArrayList<>();

    private Runnable refreshCallback;
    public void setRefreshCallback(Runnable r) {
        this.refreshCallback = r;
    }

    @FXML
    private void handleDelete() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Deletion");
        confirm.setHeaderText(null);
        confirm.setContentText(
                "Are you sure you want to delete the prescription “"
                        + prescription.getName() + "”?"
        );
        Optional<ButtonType> choice = confirm.showAndWait();
        if (choice.isEmpty() || choice.get() != ButtonType.OK) {
            return;
        }

        long id = prescription.getId();
        service.delete(id)
                .whenComplete((__, err) -> Platform.runLater(() -> {
                    if (err != null) {
                        new Alert(
                                Alert.AlertType.ERROR,
                                "Delete failed: " + err.getMessage()
                        ).showAndWait();
                    } else {
                        if (refreshCallback != null) {
                            refreshCallback.run();
                        }
                        ((Stage) deleteButton.getScene().getWindow()).close();
                    }
                }));
    }

    @FXML private TextField nameField;
    @FXML private TextField doctorField;
    @FXML private DatePicker startDatePicker;
    @FXML private DatePicker expirationDatePicker;
    @FXML private TextArea notesArea;
    @FXML private Button uploadImageButton;
    @FXML private Label imagePathLabel;
    @FXML private Spinner<Integer> timesSpinner;
    @FXML private ComboBox<RecurrenceUnit> recurrenceBox;
    @FXML private Spinner<Integer> durationSpinner;
    @FXML private ListView<String> timeSlotsListView;
    @FXML private Label timeSlotCountLabel;
    @FXML private Button addTimeSlotButton;
    @FXML private Button saveButton;
    @FXML private Button deleteButton;
    @FXML private Button cancelButton;

    @FXML
    private void initialize() {
        timesSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 24, 1)
        );
        durationSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 365, 30)
        );
        recurrenceBox.setItems(
                FXCollections.observableArrayList(RecurrenceUnit.values())
        );
        timeSlotsListView.setItems(FXCollections.observableArrayList());
        timeSlotCountLabel.setText("No times added");

        addTimeSlotButton.setOnAction(e -> handleAddTimeSlot());
        uploadImageButton.setOnAction(e -> handleUploadImage());
        saveButton.setOnAction(e -> handleSave());
        cancelButton.setOnAction(e -> handleCancel());
    }

    public void setPrescription(Prescription p) {
        this.prescription = p;
        nameField.setText(p.getName());
        doctorField.setText(p.getDoctor());
        startDatePicker.setValue(p.getStartDate());
        expirationDatePicker.setValue(p.getExpirationDate());
        notesArea.setText(p.getNotes());
        imagePathLabel.setText(
                p.getImagePath() == null ? "No file chosen" : p.getImagePath()
        );

        // —— populate recurrence fields ——
        recurrenceBox.setValue(p.getRecurrenceUnit());
        timesSpinner.getValueFactory().setValue(p.getTimesPerPeriod());
        durationSpinner.getValueFactory().setValue(p.getDurationInDays());

        // —— populate reminder-times list ——
        timeSlots.clear();
        int idx = 0;
        for (LocalTime lt : p.getReminderTimes()) {
            timeSlots.add(new ReminderTimeSlot(idx++, lt));
        }
        List<String> slotStrings = timeSlots.stream()
                .map(ReminderTimeSlot::toString)
                .collect(Collectors.toList());
        timeSlotsListView.setItems(FXCollections.observableArrayList(slotStrings));
        timeSlotCountLabel.setText(timeSlots.size() + " time(s) added");
    }

    @FXML
    private void handleAddTimeSlot() {
        ReminderTimeSlotDialogFactory.createDialog(
                recurrenceBox.getValue()
        ).showAndWait().ifPresent(slot -> {
            timeSlots.add(slot);
            timeSlotsListView.getItems().add(slot.toString());
            timeSlotCountLabel.setText(
                    timeSlots.size() + " time(s) added"
            );
        });
    }

    @FXML
    private void handleUploadImage() {
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter(
                        "Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif"
                )
        );
        File file = chooser.showOpenDialog(
                nameField.getScene().getWindow()
        );
        if (file != null) {
            prescription.setImagePath(file.toURI().toString());
            imagePathLabel.setText(file.getName());
        }
    }

    @FXML
    private void handleSave() {
        prescription.setName(nameField.getText());
        prescription.setDoctor(doctorField.getText());
        prescription.setStartDate(startDatePicker.getValue());
        prescription.setExpirationDate(expirationDatePicker.getValue());
        prescription.setNotes(notesArea.getText());

        // —— flatten and send recurrence fields ——
        prescription.setRecurrenceUnit(recurrenceBox.getValue());
        prescription.setTimesPerPeriod(timesSpinner.getValue());
        prescription.setDurationInDays(durationSpinner.getValue());

        // —— gather reminder-times and parse to LocalTime ——
        List<LocalTime> updatedTimes = timeSlotsListView.getItems().stream()
                .map(LocalTime::parse)
                .collect(Collectors.toList());
        prescription.setReminderTimes(updatedTimes);

        service.update(prescription).whenComplete((updated, err) ->
                Platform.runLater(() -> {
                    if (err != null) {
                        new Alert(Alert.AlertType.ERROR,
                                "Failed to save: " + err.getMessage())
                                .showAndWait();
                    } else {
                        if (refreshCallback != null) {
                            refreshCallback.run();
                        }
                        ((Stage) saveButton.getScene().getWindow()).close();
                    }
                })
        );
    }

    @FXML
    private void handleCancel() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }
}
