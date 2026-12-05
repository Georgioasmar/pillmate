package com.pillmate;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import com.pillmate.data.DataManagerFactory;


import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AddPrescriptionController {
    @FXML private TextField prescriptionNameField;
    @FXML private TextField doctorNameField;
    @FXML private DatePicker startDatePicker;
    @FXML private DatePicker expirationDatePicker;
    @FXML private TextArea notesArea;
    @FXML private Label imagePathLabel;
    @FXML private ListView<Medication> medicationsListView;
    @FXML private Spinner<Integer> timesSpinner;
    @FXML private ComboBox<RecurrenceUnit> recurrenceBox;
    @FXML private Spinner<Integer> durationSpinner;
    @FXML private Label timeSlotCountLabel;
    @FXML private ListView<String> timeSlotsListView;
    @FXML private Button addButton;

    private final List<ReminderTimeSlot> timeSlots = new ArrayList<>();
    private String imagePath = null;
    private final PrescriptionService service = new PrescriptionService();

    @FXML
    private void initialize() {
        // Configure spinners
        timesSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 24, 1)
        );
        durationSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 365, 30)
        );
        // Populate recurrence options and select a default
        recurrenceBox.setItems(
                FXCollections.observableArrayList(RecurrenceUnit.values())
        );
        recurrenceBox.getSelectionModel().selectFirst();
        // Populate medications list
        medicationsListView.setItems(
                FXCollections.observableArrayList(
                        DataManagerFactory.get().getAllMedications()
                )
        );
        // Initialize time-slots list view
        timeSlotsListView.setItems(FXCollections.observableArrayList());
        timeSlotCountLabel.setText("No times added");

        // Hook up add button
        addButton.setOnAction(e -> handleAdd());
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
                prescriptionNameField.getScene().getWindow()
        );
        if (file != null) {
            imagePath = file.toURI().toString();
            imagePathLabel.setText(file.getName());
        }
    }

    @FXML
    private void handleAddTimeSlot() {
        RecurrenceUnit unit = recurrenceBox.getValue();
        if (unit == null) {
            showAlert("Please select a recurrence unit first.");
            return;
        }
        ReminderTimeSlotDialogFactory.createDialog(unit)
                .showAndWait()
                .ifPresent(slot -> {
                    timeSlots.add(slot);
                    timeSlotsListView.getItems().add(slot.toString());
                    timeSlotCountLabel.setText(
                            timeSlots.size() + " time(s) added"
                    );
                });
    }

    @FXML
    private void handleAdd() {
        String name = prescriptionNameField.getText();
        String doctor = doctorNameField.getText();
        LocalDate start = startDatePicker.getValue();
        if (name.isBlank() || doctor.isBlank() || start == null) {
            showAlert("Please fill required fields: Name, Doctor, and Start Date.");
            return;
        }

        // Build schedule metadata
        Schedule schedule = buildSchedule();

        // Create prescription and set metadata
        Prescription p = new Prescription(name, doctor, start, schedule);
        p.setRecurrenceUnit(recurrenceBox.getValue());
        p.setTimesPerPeriod(timesSpinner.getValue());
        p.setDurationInDays(durationSpinner.getValue());

        // Gather actual times (custom or defaults)
        List<LocalTime> selectedTimes = timeSlots.isEmpty()
                ? generateDefaultTimes(timesSpinner.getValue())
                : timeSlots.stream()
                .map(ReminderTimeSlot::getTime)
                .collect(Collectors.toList());
        p.setReminderTimes(selectedTimes);

        p.setExpirationDate(expirationDatePicker.getValue());
        p.setNotes(notesArea.getText());
        p.setImagePath(imagePath);
        p.setLinkedMedications(
                new ArrayList<>(
                        medicationsListView.getSelectionModel().getSelectedItems()
                )
        );

        addButton.setDisable(true);
        service.add(p).whenComplete((created, err) -> {
            Platform.runLater(() -> {
                addButton.setDisable(false);
                if (err != null) {
                    showAlert("Failed to save: " + err.getMessage());
                } else {
                    Stage stage = (Stage) addButton.getScene().getWindow();
                    stage.close();
                }
            });
        });
    }

    @FXML
    private void handleCancel() {
        Stage stage = (Stage) prescriptionNameField.getScene().getWindow();
        stage.close();
    }

    private Schedule buildSchedule() {
        int times = timesSpinner.getValue();
        int duration = durationSpinner.getValue();
        RecurrenceUnit unit = recurrenceBox.getValue();
        List<LocalTime> fallback = timeSlots.isEmpty()
                ? generateDefaultTimes(times)
                : new ArrayList<>();
        Schedule sched = new Schedule(times, unit, duration, fallback);
        sched.setTimeSlots(timeSlots);
        return sched;
    }

    private List<LocalTime> generateDefaultTimes(int count) {
        List<LocalTime> defaults = new ArrayList<>();
        if (count <= 0) return defaults;
        int startHour = 9;
        int endHour = 21;
        int spanHours = endHour - startHour;
        if (count == 1) {
            defaults.add(LocalTime.of(startHour, 0));
        } else {
            double interval = (double) spanHours / (count - 1);
            for (int i = 0; i < count; i++) {
                int hour = (int) Math.round(startHour + interval * i);
                hour = (hour + 24) % 24;
                defaults.add(LocalTime.of(hour, 0));
            }
        }
        return defaults;
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
