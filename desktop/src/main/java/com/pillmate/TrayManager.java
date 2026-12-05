package com.pillmate;

import javafx.application.Platform;
import javafx.stage.Stage;

import java.awt.*;
import java.awt.event.ActionListener;

public class TrayManager {

    public static void setupTray(Stage primaryStage) {
        if (!SystemTray.isSupported()) return;

        try {
            SystemTray tray = SystemTray.getSystemTray();
            Image image = Toolkit.getDefaultToolkit().createImage(
                    TrayManager.class.getResource("/icon.png")
            );

            // Create popup menu
            PopupMenu popup = new PopupMenu();
            MenuItem openItem = new MenuItem("Open PillMate");
            MenuItem exitItem = new MenuItem("Quit");

            openItem.addActionListener(e -> Platform.runLater(() -> {
                primaryStage.show();
                primaryStage.toFront();
            }));

            exitItem.addActionListener(e -> {
                tray.remove(tray.getTrayIcons()[0]);
                Platform.exit();
                System.exit(0);
            });

            popup.add(openItem);
            popup.add(exitItem);

            TrayIcon trayIcon = new TrayIcon(image, "PillMate", popup);
            trayIcon.setImageAutoSize(true);
            trayIcon.addActionListener(e -> Platform.runLater(primaryStage::show));

            tray.add(trayIcon);

            // Override default close behavior
            Platform.setImplicitExit(false);
            primaryStage.setOnCloseRequest(event -> {
                event.consume();      // prevent actual close
                primaryStage.hide();  // hide to tray
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
