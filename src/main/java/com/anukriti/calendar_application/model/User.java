package com.anukriti.calendar_application.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.ZoneId;


@Getter
@AllArgsConstructor
public class User {
    private final String userId;
    private final String name;
    private final String email;
    private final ZoneId timezone;
}
