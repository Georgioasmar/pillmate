package com.pillmate;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import javafx.scene.control.TableCell;
import javafx.scene.control.Button;
import javafx.util.Callback;


import java.util.List;

public class MedicationsController {

    private final MedicationApiClient api = new MedicationApiClient();

    // Your TableView
    @FXML
    private TableView<Medication> medicationsList;

    // The five columns you defined in FXML
    @FXML private TableColumn<Medication, String> colName;
    @FXML private TableColumn<Medication, String> colDosage;
    @FXML private TableColumn<Medication, String> colForm;
    @FXML private TableColumn<Medication, Integer> colStock;
    @FXML private TableColumn<Medication, Integer> colMin;
    @FXML private TableColumn<Medication, Void> colEdit;


    @FXML
    private void initialize() {
        // … your other column setups …

        // EDIT column as plain “…” button
        colEdit.setCellFactory(new Callback<>() {
            @Override
            public TableCell<Medication, Void> call(TableColumn<Medication, Void> param) {
                return new TableCell<>() {
                    private final Button editBtn = new Button("⋮");
                    {
                        editBtn.setOnAction(evt -> {
                            Medication med = getTableView().getItems().get(getIndex());
                            EditMedicationDialog.show(
                                    med,
                                    AppNavigator.getStage(),
                                    MedicationsController.this::loadMedications
                            );
                        });
                    }
                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        setGraphic(empty ? null : editBtn);
                    }
                };
            }
        });

        // finally load your data
        loadMedications();
    }

    private void loadMedications() {
        api.fetchAll().thenAccept(list -> {
            Platform.runLater(() -> {
                medicationsList.getItems().setAll(list);
            });
        });
    }

    @FXML
    private void handleAddMedication() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AddMedicationView.fxml"));
            Parent root = loader.load();

            Stage dialog = new Stage();
            dialog.setTitle("Add Medication");
            dialog.setScene(new Scene(root));
            dialog.initOwner(AppNavigator.getStage());
            dialog.showAndWait();

            Medication medication = (Medication) dialog.getUserData();
            if (medication != null) {
                api.create(medication)
                        .thenRun(this::loadMedications);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
