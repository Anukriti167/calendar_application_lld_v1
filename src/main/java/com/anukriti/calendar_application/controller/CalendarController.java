package com.anukriti.calendar_application.controller;

import com.anukriti.calendar_application.model.RecurrenceRule;
import com.anukriti.calendar_application.service.ScheduleService;
import com.anukriti.calendar_application.service.UserAvailabilityService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/event")
public class CalendarController {
    private final ScheduleService scheduleService;
    private final UserAvailabilityService userAvailabilityService;

    // createEvent
    @PostMapping("/create")
    public void createEvent(@RequestParam String title,
                            @RequestParam LocalDateTime startTime,
                            @RequestParam LocalDateTime endTime,
                            @RequestParam String organizerId,
                            @RequestBody List<String> participants,
                            @RequestBody RecurrenceRule rule){
        scheduleService.createEvent(title, startTime, endTime, organizerId, participants, rule);
    }

    // updateEvent
    @PutMapping("/{eventId}")
    public void update(@PathVariable String eventId){
        scheduleService.update(eventId);
    }

    // deleteEvent
    @DeleteMapping("/{eventId}")
    public void delete(@PathVariable String eventId){
        scheduleService.delete(eventId);
    }

    // getEvents(user, dateRange)
    @GetMapping("/calendar")
    public List<String> calendarEvents(@RequestParam String calendarId){
        return scheduleService.calendarEvents(calendarId);
    }

    // checkAvailability(user, startTime, endTime)
    @GetMapping("/availability")
    public boolean isAvailable(@RequestParam String userId, @RequestParam LocalDateTime start, @RequestParam LocalDateTime end){
        return userAvailabilityService.isAvailable(userId, start, end);
    }
}
