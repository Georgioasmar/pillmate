package com.pillmate;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.MonthDay;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)

public class ReminderTimeSlot {
    private LocalTime time;
    private DayOfWeek dayOfWeek;
    private Integer dayOfMonth;
    private MonthDay monthDay;

    // add this:
    public ReminderTimeSlot() { }

    public ReminderTimeSlot(LocalTime time,
                            DayOfWeek dayOfWeek,
                            Integer dayOfMonth,
                            MonthDay monthDay) {
        this.time        = time;
        this.dayOfWeek   = dayOfWeek;
        this.dayOfMonth  = dayOfMonth;
        this.monthDay    = monthDay;
    }

    // new setters:
    public void setTime(LocalTime time)         { this.time       = time;       }
    public void setDayOfWeek(DayOfWeek dow)     { this.dayOfWeek  = dow;        }
    public void setDayOfMonth(Integer dom)      { this.dayOfMonth = dom;        }
    public void setMonthDay(MonthDay md)        { this.monthDay   = md;         }

    // existing getters…
    public LocalTime getTime()                  { return time;       }
    public DayOfWeek getDayOfWeek()             { return dayOfWeek;  }
    public Integer getDayOfMonth()              { return dayOfMonth; }
    public MonthDay getMonthDay()               { return monthDay;   }



    @Override
    public String toString() {
        if (time == null) {
            return "";
        }
        // format as "HH:mm"
        return String.format("%02d:%02d",
                time.getHour(),
                time.getMinute()
        );
    }



    /** Daily: time only **/
    public ReminderTimeSlot(LocalTime time) {
        this(time, null, null, null);
    }

    /** Weekly: day-of-week + time **/
    public ReminderTimeSlot(DayOfWeek dayOfWeek, LocalTime time) {
        this(time, dayOfWeek, null, null);
    }

    /** Monthly: day-of-month + time **/
    public ReminderTimeSlot(Integer dayOfMonth, LocalTime time) {
        this(time, null, dayOfMonth, null);
    }

    /** Yearly: month-day + time **/
    public ReminderTimeSlot(MonthDay monthDay, LocalTime time) {
        this(time, null, null, monthDay);
    }

}
