package com.pillmate;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import java.time.*;

public class ReminderTimeSlotDialogFactory {

    public static Dialog<ReminderTimeSlot> createDialog(RecurrenceUnit recurrence) {
        Dialog<ReminderTimeSlot> dialog = new Dialog<>();
        dialog.setTitle("Add Time Slot");

        Label label = new Label();
        ComboBox<DayOfWeek> dayOfWeekBox = new ComboBox<>();
        ComboBox<Month> monthBox = new ComboBox<>();
        Spinner<Integer> dayOfMonthSpinner = new Spinner<>(1, 31, 1);
        Spinner<Integer> hourSpinner = new Spinner<>(0, 23, 9);
        Spinner<Integer> minuteSpinner = new Spinner<>(0, 59, 0);

        VBox content = new VBox(10);

        switch (recurrence) {
            case DAILY:
                label.setText("Time:");
                content.getChildren().addAll(label, hourSpinner, minuteSpinner);
                break;
            case WEEKLY:
                label.setText("Day of Week + Time:");
                dayOfWeekBox.getItems().setAll(DayOfWeek.values());
                dayOfWeekBox.getSelectionModel().selectFirst();
                content.getChildren().addAll(label, dayOfWeekBox, hourSpinner, minuteSpinner);
                break;
            case MONTHLY:
                label.setText("Day of Month + Time:");
                content.getChildren().addAll(label, dayOfMonthSpinner, hourSpinner, minuteSpinner);
                break;
            case YEARLY:
                label.setText("Month + Day + Time:");
                monthBox.getItems().setAll(Month.values());
                monthBox.getSelectionModel().selectFirst();
                content.getChildren().addAll(label, monthBox, dayOfMonthSpinner, hourSpinner, minuteSpinner);
                break;
        }

        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(button -> {
            if (button == ButtonType.OK) {
                LocalTime time = LocalTime.of(hourSpinner.getValue(), minuteSpinner.getValue());

                switch (recurrence) {
                    case DAILY:
                        return new ReminderTimeSlot(time);
                    case WEEKLY:
                        return new ReminderTimeSlot(dayOfWeekBox.getValue(), time);
                    case MONTHLY:
                        return new ReminderTimeSlot(dayOfMonthSpinner.getValue(), time);
                    case YEARLY:
                        Month month = monthBox.getValue();
                        int day = dayOfMonthSpinner.getValue();
                        return new ReminderTimeSlot(MonthDay.of(month, day), time);
                }
            }
            return null;
        });

        return dialog;
    }
}
