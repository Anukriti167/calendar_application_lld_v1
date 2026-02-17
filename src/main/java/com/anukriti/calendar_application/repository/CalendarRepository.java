package com.anukriti.calendar_application.repository;

import com.anukriti.calendar_application.exception.CalendarDoesNotExist;
import com.anukriti.calendar_application.exception.EventDoesNotExist;
import com.anukriti.calendar_application.model.Calendar;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class CalendarRepository {
    private final Map<String, Calendar> calendarMap = new ConcurrentHashMap<>();

    public Calendar findById(String calendarId){
        if(!calendarMap.containsKey(calendarId)){
            throw new EventDoesNotExist();
        }
        return calendarMap.get(calendarId);
    }

    public void save(Calendar calendar){
        calendarMap.put(calendar.getCalendarId(), calendar);
    }

    public Calendar findByOwnerId(String ownerId){
        for(Calendar c: calendarMap.values()){
            if(c.getOwnerId() == ownerId){
                return c;
            }
        }
        throw new CalendarDoesNotExist();
    }
}
