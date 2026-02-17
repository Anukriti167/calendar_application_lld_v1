package com.anukriti.calendar_application.service;

import com.anukriti.calendar_application.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class UserAvailabilityService {
    private final ScheduleService scheduleService;

    //* Check user availability
    public boolean isAvailable(String userId, LocalDateTime start, LocalDateTime end){
        return !scheduleService.hasConflict(userId, start, end);
    }
}
