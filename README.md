# PillMate

We knew people who sometimes forgot to take their medication. Our team wondered whether a reminder would be easier to notice if it appeared on whichever device someone was using. For someone working at a computer, that meant a desktop pop-up.

We built a desktop prototype that turns recurring prescriptions into scheduled reminders and lets people mark a dose as taken. Mobile reminders were part of our original vision. This repository contains the desktop client and shared backend.

**Stack** · Java 17, JavaFX, Spring Boot, Spring Data JPA and MySQL.

## Follow a reminder

Add a fictional medication, create a recurring prescription, then inspect the reminder list and mark an entry as taken. The desktop module contains scheduling and tray notification code. The backend exposes medication, prescription and reminder endpoints on port 8081.

## Local demo

1. Install JDK 17, Maven and MySQL. Create an empty pillmate database and a dedicated local database user.
2. Set DB_USER and DB_PASSWORD in the backend terminal. From backend run `mvn spring-boot:run`.
3. From desktop run `mvn javafx:run` in a second terminal with a graphical desktop.
4. The demo login is test@pillmate.com with password 1234. This is a local UI gate with no account isolation. Use fictional records only.

The original team demonstrated the client and server together. This archived revision still needs an end-to-end check.
