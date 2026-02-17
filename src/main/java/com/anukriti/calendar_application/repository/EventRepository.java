package com.anukriti.calendar_application.repository;

import com.anukriti.calendar_application.exception.EventDoesNotExist;
import com.anukriti.calendar_application.model.Event;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class EventRepository {
    private final Map<String, Event> eventMap = new ConcurrentHashMap<>();

    public Event findById(String eventId){
        if(!eventMap.containsKey(eventId)){
            throw new EventDoesNotExist();
        }
        return eventMap.get(eventId);
    }

    public void save(Event event){
        eventMap.put(event.getEventId(), event);
    }

    public void delete(String eventId){
        if(!eventMap.containsKey(eventId)){
            throw new EventDoesNotExist();
        }
        eventMap.remove(eventId);
    }
}
