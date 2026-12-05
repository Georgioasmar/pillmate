package com.pillmate.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reminders")
public class Reminder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // link back to the prescription
    @Column(nullable = false)
    private Long prescriptionId;

    @Column(nullable = false)
    private LocalDateTime dateTime;

    @Column(nullable = false)
    private boolean taken = false;

    // --- constructors, getters, setters ---

    protected Reminder() { /* for JPA */ }

    public Reminder(Long prescriptionId, LocalDateTime dateTime) {
        this.prescriptionId = prescriptionId;
        this.dateTime       = dateTime;
    }

    public Long getId() { return id; }
    public Long getPrescriptionId() { return prescriptionId; }
    public LocalDateTime getDateTime() { return dateTime; }
    public boolean isTaken() { return taken; }
    public void setTaken(boolean taken) { this.taken = taken; }
}
