package com.anukriti.calendar_application.model;

import lombok.Getter;
import java.time.LocalDate;

@Getter
public class RecurrenceRule {
    private final RecurrenceFrequency frequency;
    private final int interval;
    private final LocalDate endDate;

    public RecurrenceRule(RecurrenceFrequency frequency, int interval, LocalDate endDate) {
        if(interval <= 0){
            throw new IllegalArgumentException("Interval must be 1 or more than 1");
        }
        this.frequency = frequency;
        this.interval = interval;
        this.endDate = endDate;
    }
}
