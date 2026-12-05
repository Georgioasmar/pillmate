package com.pillmate.backend.web;

import java.time.LocalDateTime;

public class ReminderDto {
    public Long   id;
    public String prescriptionName;
    public LocalDateTime dateTime;
    public boolean taken;

    public ReminderDto(Long id,
                       String prescriptionName,
                       LocalDateTime dateTime,
                       boolean taken) {
        this.id                = id;
        this.prescriptionName  = prescriptionName;
        this.dateTime          = dateTime;
        this.taken             = taken;
    }
}
