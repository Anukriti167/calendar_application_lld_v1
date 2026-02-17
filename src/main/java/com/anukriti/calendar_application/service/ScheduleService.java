package com.anukriti.calendar_application.service;

import com.anukriti.calendar_application.model.Calendar;
import com.anukriti.calendar_application.model.Event;
import com.anukriti.calendar_application.model.RecurrenceFrequency;
import com.anukriti.calendar_application.model.RecurrenceRule;
import com.anukriti.calendar_application.repository.CalendarRepository;
import com.anukriti.calendar_application.repository.EventRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ScheduleService {
    private final EventRepository eventRepository;
    private final CalendarRepository calendarRepository;

    //* Create, update, delete, view events
    public void createEvent(String title, LocalDateTime startTime, LocalDateTime endTime, String organizerId, List<String> participants, RecurrenceRule rule){
        if(hasConflict(organizerId, startTime, endTime)){
            throw new RuntimeException("Time Conflict Detected");
        }

        Event event = new Event(UUID.randomUUID().toString(), title, startTime, endTime, organizerId, participants, rule);
        eventRepository.save(event);

        Calendar calendar = calendarRepository.findByOwnerId(organizerId);
        calendar.getEvents().add(event.getEventId());
        calendarRepository.save(calendar);
    }

    public void update(String eventId){
        Event event = eventRepository.findById(eventId);
        eventRepository.save(event);
    }

    public void delete(String eventId){
        Event event = eventRepository.findById(eventId);

        Calendar calendar = calendarRepository.findByOwnerId(event.getOrganizerId());
        calendar.getEvents().remove(eventId);
        calendarRepository.save(calendar);

        eventRepository.delete(eventId);
    }

    public Event viewEvent(String eventId){
        return eventRepository.findById(eventId);
    }

    //* Schedule meetings with participants
    public void addParticipants(String eventId, String participantId){
        Event event = eventRepository.findById(eventId);
        event.getParticipants().add(participantId);
        eventRepository.save(event);
    }

    //* Get Events of a Calendar
    public List<String> calendarEvents(String calendarId){
        Calendar calendar = calendarRepository.findById(calendarId);
        return calendar.getEvents();
    }

    //* Detect time conflicts
    public boolean hasConflict(String userId, LocalDateTime start, LocalDateTime end){
        Calendar calendar = calendarRepository.findByOwnerId(userId);

        for (String eventId: calendar.getEvents()){
            Event existing = eventRepository.findById(eventId);

            if(start.isBefore(existing.getEndTime()) && end.isAfter(existing.getStartTime())){
                return true;
            }
        }
        return false;
    }

    //* Support recurring events
    public List<LocalDateTime> generateOccurances(String eventId, LocalDateTime rangeStart, LocalDateTime rangeEnd){
        Event event = eventRepository.findById(eventId);
        RecurrenceRule rule = event.getRule();

        if(rule == null || rule.getFrequency() == RecurrenceFrequency.NONE){
            return List.of(event.getStartTime());
        }

        List<LocalDateTime> occurances = new ArrayList<>();
        LocalDateTime current = event.getStartTime();

        while(rule.getEndDate() == null || !current.toLocalDate().isAfter(rule.getEndDate()) && !current.isAfter(rangeEnd)){
            if(!current.isBefore(rangeStart)){
                occurances.add(current);
            }

            switch (rule.getFrequency()){
                case DAILY -> current = current.plusDays(rule.getInterval());
                case WEEKLY -> current = current.plusWeeks(rule.getInterval());
                case MONTHLY -> current = current.plusMonths(rule.getInterval());
                case YEARLY -> current = current.plusYears(rule.getInterval());
            }
        }
        return occurances;
    }

}
