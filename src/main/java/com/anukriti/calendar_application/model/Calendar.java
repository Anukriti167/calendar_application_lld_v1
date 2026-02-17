package com.anukriti.calendar_application.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class Calendar {
    private final String calendarId;
    private final String ownerId;
    private final List<String> events;
}
