package com.pillmate.backend.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "prescription")
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String doctor;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "expiration_date")
    private LocalDate expirationDate;

    @Column(length = 2000)
    private String notes;

    @Column(name = "image_path")
    private String imagePath;

    @ManyToMany
    @JoinTable(
            name = "prescription_medications",
            joinColumns = @JoinColumn(name = "prescription_id"),
            inverseJoinColumns = @JoinColumn(name = "medication_id")
    )
    private List<Medication> medications;

    // ── schedule fields ────────────────────────────────────────────────────────

    @Column(name = "times_per_period")
    private Integer timesPerPeriod;

    @Enumerated(EnumType.STRING)
    @Column(name = "recurrence_unit", length = 20)
    private RecurrenceUnit recurrenceUnit;

    @Column(name = "duration_in_days")
    private Integer durationInDays;

    @ElementCollection
    @CollectionTable(
            name = "prescription_reminder_times",
            joinColumns = @JoinColumn(name = "prescription_id")
    )
    @Column(name = "reminder_time")
    private List<LocalTime> reminderTimes;

    // ── getters & setters ───────────────────────────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDoctor() { return doctor; }
    public void setDoctor(String doctor) { this.doctor = doctor; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDate expirationDate) { this.expirationDate = expirationDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public List<Medication> getMedications() { return medications; }
    public void setMedications(List<Medication> medications) { this.medications = medications; }

    public Integer getTimesPerPeriod() { return timesPerPeriod; }
    public void setTimesPerPeriod(Integer timesPerPeriod) { this.timesPerPeriod = timesPerPeriod; }

    public RecurrenceUnit getRecurrenceUnit() { return recurrenceUnit; }
    public void setRecurrenceUnit(RecurrenceUnit recurrenceUnit) {
        this.recurrenceUnit = recurrenceUnit;
    }

    public Integer getDurationInDays() { return durationInDays; }
    public void setDurationInDays(Integer durationInDays) {
        this.durationInDays = durationInDays;
    }

    public List<LocalTime> getReminderTimes() { return reminderTimes; }
    public void setReminderTimes(List<LocalTime> reminderTimes) {
        this.reminderTimes = reminderTimes;
    }
}

