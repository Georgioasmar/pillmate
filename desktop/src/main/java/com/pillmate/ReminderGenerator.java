package com.pillmate;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ReminderGenerator {

    public static List<Reminder> generateReminders(Schedule schedule,
                                                   Prescription prescription) {
        List<Reminder> reminders = new ArrayList<>();

        LocalDate start = prescription.getStartDate();
        if (start == null) {
            start = LocalDate.now();
        }
        int duration = schedule.getDurationDays();

        for (int dayOffset = 0; dayOffset < duration; dayOffset++) {
            LocalDate currentDay = start.plusDays(dayOffset);

            if (!schedule.getTimeSlots().isEmpty()) {
                for (ReminderTimeSlot slot : schedule.getTimeSlots()) {
                    LocalDateTime dateTime = currentDay.atTime(slot.getTime());

                    switch (schedule.getRecurrenceUnit()) {
                        case DAILY -> {
                            reminders.add(
                                    new Reminder(prescription.getId(),
                                            prescription.getName(),
                                            dateTime,
                                            false)      // initialize “taken” to false

                            );
                        }
                        case WEEKLY -> {
                            if (currentDay.getDayOfWeek() == slot.getDayOfWeek()) {
                                reminders.add(
                                        new Reminder(prescription.getId(),
                                                prescription.getName(),
                                                dateTime,
                                                false)      // initialize “taken” to false

                                );
                            }
                        }
                        case MONTHLY -> {
                            if (currentDay.getDayOfMonth() == slot.getDayOfMonth()) {
                                reminders.add(
                                        new Reminder(prescription.getId(),
                                                prescription.getName(),
                                                dateTime,
                                                false)      // initialize “taken” to false

                                );
                            }
                        }
                        case YEARLY -> {
                            if (slot.getMonthDay() != null
                                    && slot.getMonthDay().getMonth() == currentDay.getMonth()
                                    && slot.getMonthDay().getDayOfMonth() == currentDay.getDayOfMonth()
                            ) {
                                reminders.add(
                                        new Reminder(prescription.getId(),
                                                prescription.getName(),
                                                dateTime,
                                                false)      // initialize “taken” to false

                                );
                            }
                        }
                    }
                }
            } else {
                for (LocalTime time : schedule.getReminderTimes()) {
                    LocalDateTime dateTime = currentDay.atTime(time);
                    reminders.add(
                            new Reminder(prescription.getId(),
                                    prescription.getName(),
                                    dateTime,
                                    false)      // initialize “taken” to false

                    );
                }
            }
        }

        return reminders;
    }

}
