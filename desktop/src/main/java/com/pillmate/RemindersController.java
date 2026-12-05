package com.pillmate;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.CheckBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableCell;


import java.util.List;

public class RemindersController {

    @FXML private TableView<Reminder> remindersTable;
    @FXML private TableColumn<Reminder, String> dateColumn;
    @FXML private TableColumn<Reminder, String> timeColumn;
    @FXML private TableColumn<Reminder, String> nameColumn;
    @FXML private TableColumn<Reminder, Boolean> takenColumn;
    @FXML private TableColumn<Reminder, Void> deleteColumn;


    // Now wired to your backend
    private final ReminderService reminderService = new ReminderService();

    @FXML
    private void initialize() {
        // 1) Configure columns exactly as before
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        timeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("prescriptionName"));

        takenColumn.setCellValueFactory(new PropertyValueFactory<>("taken"));
        takenColumn.setCellFactory(CheckBoxTableCell.forTableColumn(takenColumn));

        remindersTable.setEditable(true);
        takenColumn.setEditable(true);


        // 4) Configure the “Delete” column with a trash-button
        deleteColumn.setCellFactory(col -> new TableCell<Reminder, Void>() {
            private final Button del = new Button("🗑");

            {
                del.setOnAction(e -> {
                    Reminder r = getTableView().getItems().get(getIndex());
                    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                            "Delete reminder for “" + r.getPrescriptionName() + "” at "
                                    + r.getDateTime() + "?", ButtonType.YES, ButtonType.NO);
                    confirm.showAndWait()
                            .filter(bt -> bt == ButtonType.YES)
                            .ifPresent(bt -> {
                                // call backend, then update UI
                                reminderService.deleteReminder(r.getId())
                                        .thenRun(() -> Platform.runLater(() ->
                                                getTableView().getItems().remove(r)
                                        ));
                            });
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : del);
            }
        });



        // 2) Fetch from the backend and populate, with logging and error handling
        reminderService.getAll()
                .thenAccept(list -> {
                    System.out.println("Fetched from server: " + list);
                    Platform.runLater(() -> {
                        ObservableList<Reminder> data = FXCollections.observableArrayList(list);

                        // 3) Listen for user checks and persist them
                        data.forEach(r ->
                                r.takenProperty().addListener((obs, was, now) -> {
                                    if (now) {
                                        reminderService.markAsTaken(r.getId());
                                    }
                                })
                        );

                        remindersTable.setItems(data);
                        System.out.println("Table now has " + data.size() + " rows");
                    });
                })
                .exceptionally(ex -> {
                    System.err.println("Error fetching reminders:");
                    ex.printStackTrace();
                    return null;
                });
    }

    @FXML
    private void handleSetReminder() {
        System.out.println("Set Reminder clicked.");
    }
}
