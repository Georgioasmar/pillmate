package com.pillmate;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;import javafx.collections.ObservableList;

import com.pillmate.RecurrenceUnit;                    // adjust the package if needed

@JsonIgnoreProperties(ignoreUnknown = true)
public class Prescription {
    private long id;

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty doctorName = new SimpleStringProperty();
    private final ObjectProperty<LocalDate> startDate = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalDate> expirationDate = new SimpleObjectProperty<>();
    // —— recurrence fields ——
    private final IntegerProperty timesPerPeriod =
            new SimpleIntegerProperty();
    private final ObjectProperty<RecurrenceUnit> recurrenceUnit =
            new SimpleObjectProperty<>();
    private final IntegerProperty durationInDays =
            new SimpleIntegerProperty();
    // if you want to store LocalTime slots:
    private final ListProperty<LocalTime> reminderTimes =
            new SimpleListProperty<>(FXCollections.observableArrayList());

    private final StringProperty notes = new SimpleStringProperty();
    private final StringProperty imagePath = new SimpleStringProperty();
    private final ListProperty<Medication> linkedMedications =
            new SimpleListProperty<>(FXCollections.observableArrayList());
    private Schedule schedule;

    public Prescription() { }

    public Prescription(String name, String doctor, LocalDate startDate, Schedule schedule) {
        this.name.set(name);
        this.doctorName.set(doctor);
        this.startDate.set(startDate);
        this.schedule = schedule;
    }

    @JsonProperty("name")
    public String getName() { return name.get(); }
    @JsonProperty("name")
    public void setName(String name) { this.name.set(name); }

    @JsonProperty("doctor")
    public String getDoctor() { return this.doctorName.get(); }
    @JsonProperty("doctor")
    public void setDoctor(String doctor) { this.doctorName.set(doctor); }

    @JsonProperty("startDate")
    public LocalDate getStartDate() { return startDate.get(); }
    @JsonProperty("startDate")
    public void setStartDate(LocalDate startDate) { this.startDate.set(startDate); }

    @JsonProperty("expirationDate")
    public LocalDate getExpirationDate() { return expirationDate.get(); }
    @JsonProperty("expirationDate")
    public void setExpirationDate(LocalDate expirationDate) { this.expirationDate.set(expirationDate); }

    @JsonProperty("notes")
    public String getNotes() { return notes.get(); }
    @JsonProperty("notes")
    public void setNotes(String notes) { this.notes.set(notes); }

    @JsonProperty("imagePath")
    public String getImagePath() { return imagePath.get(); }
    @JsonProperty("imagePath")
    public void setImagePath(String imagePath) { this.imagePath.set(imagePath); }

    @JsonProperty("linkedMedications")
    public ObservableList<Medication> getLinkedMedications() { return linkedMedications.get(); }
    @JsonProperty("linkedMedications")
    public void setLinkedMedications(List<Medication> meds) {
        this.linkedMedications.set(FXCollections.observableArrayList(meds));
    }

    @JsonProperty("schedule")
    public Schedule getSchedule() { return schedule; }
    @JsonProperty("schedule")
    public void setSchedule(Schedule schedule) { this.schedule = schedule; }

    // timesPerPeriod
    @JsonProperty("timesPerPeriod")
    public int getTimesPerPeriod() {
        return timesPerPeriod.get();
    }
    @JsonProperty("timesPerPeriod")
    public void setTimesPerPeriod(int times) {
        this.timesPerPeriod.set(times);
    }

    // recurrenceUnit
    @JsonProperty("recurrenceUnit")
    public RecurrenceUnit getRecurrenceUnit() {
        return recurrenceUnit.get();
    }
    @JsonProperty("recurrenceUnit")
    public void setRecurrenceUnit(RecurrenceUnit unit) {
        this.recurrenceUnit.set(unit);
    }

    // durationInDays
    @JsonProperty("durationInDays")
    public int getDurationInDays() {
        return durationInDays.get();
    }
    @JsonProperty("durationInDays")
    public void setDurationInDays(int days) {
        this.durationInDays.set(days);
    }

    // reminderTimes
    @JsonProperty("reminderTimes")
    public ObservableList<LocalTime> getReminderTimes() {
        return reminderTimes.get();
    }
    @JsonProperty("reminderTimes")
    public void setReminderTimes(List<LocalTime> times) {
        this.reminderTimes.set(FXCollections.observableArrayList(times));
    }





}
