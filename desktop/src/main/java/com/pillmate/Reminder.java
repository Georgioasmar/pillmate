package com.pillmate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;  // ← import
import com.fasterxml.jackson.annotation.JsonProperty;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

@JsonIgnoreProperties(ignoreUnknown = true)  // ← add this
public class Reminder {
    private String prescriptionName;
    private LocalDateTime dateTime;
    private final long id;

    // ← backing field for the “Taken” checkbox
    private final BooleanProperty taken = new SimpleBooleanProperty(false);

    /**
     * Jackson will use this constructor when deserializing from JSON.
     * It maps JSON properties "id", "prescriptionName", "dateTime", and "taken".
     */
    @JsonCreator
    public Reminder(
            @JsonProperty("id") long id,
            @JsonProperty("prescriptionName") String prescriptionName,
            @JsonProperty("dateTime") LocalDateTime dateTime,
            @JsonProperty("taken") boolean taken
    ) {
        this.id                = id;
        this.prescriptionName  = prescriptionName;
        this.dateTime          = dateTime;
        this.taken.set(taken);
    }

    // ← no-arg constructor in case any frameworks need it
    public Reminder() {
        this.id = 0;
    }

    public long getId() {
        return id;
    }

    public String getPrescriptionName() {
        return prescriptionName;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {
        return prescriptionName + " at " + dateTime.toString();
    }

    // existing convenience formatters
    public String getDate() {
        return dateTime.toLocalDate()
                .format(DateTimeFormatter.ISO_DATE);
    }

    public String getTime() {
        return dateTime.toLocalTime()
                .format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    // → JSON-backed getter/setter for the taken flag
    public boolean isTaken() {
        return taken.get();
    }

    public void setTaken(boolean value) {
        taken.set(value);
    }

    public BooleanProperty takenProperty() {
        return taken;
    }
}
