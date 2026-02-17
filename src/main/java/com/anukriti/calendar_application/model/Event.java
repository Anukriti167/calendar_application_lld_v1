package com.anukriti.calendar_application.model;

import lombok.Getter;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Getter
public class Event {
    private final String eventId;
    private final String title;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final String organizerId;
    private final List<String> participants;
    private final RecurrenceRule rule;
    private EventStatus status;

    public Event(String eventId, String title, LocalDateTime startTime, LocalDateTime endTime, String organizerId, List<String> participants, RecurrenceRule rule) {
        if(endTime.isBefore(startTime)){
            throw new IllegalArgumentException("End time must be after start time");
        }
        this.eventId = eventId;
        this.title = title;
        this.startTime = startTime;
        this.endTime = endTime;
        this.organizerId = organizerId;
        this.participants = participants;
        this.rule = rule;
        this.status = EventStatus.SCHEDULED;
    }

    public void cancel(){
        this.status = EventStatus.CANCELLED;
    }
}
