package com.pillmate;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


@JsonIgnoreProperties(ignoreUnknown = true)

public class Schedule implements Serializable {
    private LocalDate startDate;
    private int timesPerPeriod;
    private RecurrenceUnit recurrenceUnit;
    private int durationInDays;
    private List<LocalTime> reminderTimes;
    private List<ReminderTimeSlot> timeSlots = new ArrayList<>();

    // add this:
    public Schedule() { }

    public Schedule(int timesPerPeriod,
                    RecurrenceUnit recurrenceUnit,
                    int durationInDays,
                    List<LocalTime> reminderTimes) {
        this.timesPerPeriod   = timesPerPeriod;
        this.recurrenceUnit   = recurrenceUnit;
        this.durationInDays   = durationInDays;
        this.reminderTimes    = reminderTimes;
    }

    // new setters for all JSON fields:

    @JsonProperty("startDate")
    public void setStartDate(LocalDate startDate)           { this.startDate    = startDate;    }
    @JsonProperty("timesPerPeriod")
    public void setTimesPerPeriod(int timesPerPeriod)       { this.timesPerPeriod = timesPerPeriod; }
    @JsonProperty("recurrenceUnit")
    public void setRecurrenceUnit(RecurrenceUnit unit)      { this.recurrenceUnit = unit;       }
    @JsonProperty("durationInDays")
    public void setDurationInDays(int days)                 { this.durationInDays = days;       }
    @JsonProperty("reminderTimes")
    public void setReminderTimes(List<LocalTime> times)     { this.reminderTimes  = times;      }
    @JsonProperty("timeSlots")
    public void setTimeSlots(List<ReminderTimeSlot> slots)  { this.timeSlots      = slots;      }

    // existing getters…
    @JsonProperty("startDate")
    public LocalDate getStartDate()                         { return startDate;   }
    @JsonProperty("timesPerPeriod")
    public int getTimesPerPeriod()                          { return timesPerPeriod; }
    @JsonProperty("recurrenceUnit")
    public RecurrenceUnit getRecurrenceUnit()               { return recurrenceUnit; }
    @JsonProperty("durationInDays")
    public int getDurationDays()                            { return durationInDays; }
    @JsonProperty("reminderTimes")
    public List<LocalTime> getReminderTimes()               { return reminderTimes;   }
    @JsonProperty("timeSlots")
    public List<ReminderTimeSlot> getTimeSlots()            { return timeSlots;       }
}
