package com.pillmate;

import java.awt.*;
import java.awt.TrayIcon.MessageType;

public class SystemNotifier {

    public static void showNotification(String title, String message) {
        if (!SystemTray.isSupported()) {
            System.out.println("SystemTray not supported.");
            return;
        }

        try {
            System.out.println("Triggering system notification...");

            SystemTray tray = SystemTray.getSystemTray();
            Image image = Toolkit.getDefaultToolkit().createImage(
                    SystemNotifier.class.getResource("/icon.png")
            );

            TrayIcon trayIcon = new TrayIcon(image, "PillMate");
            trayIcon.setImageAutoSize(true);
            trayIcon.setToolTip("PillMate Reminder");

            // Add icon temporarily to tray
            tray.add(trayIcon);

            // ✅ Display native system notification (no center popup)
            trayIcon.displayMessage(title, message, MessageType.NONE);

            // Let it display before removing from tray
            Thread.sleep(3000);
            tray.remove(trayIcon);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
