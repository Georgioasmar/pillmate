package com.pillmate;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.*;

public class ReminderScheduler {

    private static ScheduledExecutorService executor;
    private static final Set<String> triggeredReminders = new HashSet<>();

    public static void start(List<Prescription> prescriptions) {
        if (executor != null && !executor.isShutdown()) {
            executor.shutdownNow();
        }

        executor = Executors.newSingleThreadScheduledExecutor();

        System.out.println("ReminderScheduler started with " + prescriptions.size() + " prescriptions.");

        executor.scheduleAtFixedRate(() -> {
            LocalDateTime now = LocalDateTime.now().withSecond(0).withNano(0);
            System.out.println("Checking reminders at: " + now);

            for (Prescription p : prescriptions) {
                List<Reminder> reminders = ReminderGenerator.generateReminders(p.getSchedule(), p);
                for (Reminder r : reminders) {
                    if (r.getDateTime().equals(now) && !triggeredReminders.contains(r.toString())) {
                        triggeredReminders.add(r.toString());
                        System.out.println("Triggering reminder for: " + r.getPrescriptionName() + " at " + r.getDateTime());
                        SystemNotifier.showNotification(
                                "Time to take " + r.getPrescriptionName(),
                                now.toLocalTime().toString()
                        );
                    }
                }
            }
        }, 0, 1, TimeUnit.MINUTES);
    }

    public static void stop() {
        executor.shutdownNow();
    }
}
