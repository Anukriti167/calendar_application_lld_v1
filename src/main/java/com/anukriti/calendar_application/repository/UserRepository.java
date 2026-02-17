package com.anukriti.calendar_application.repository;

import com.anukriti.calendar_application.exception.UserDoesNotExist;
import com.anukriti.calendar_application.model.User;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {
    private final Map<String, User> userMap = new ConcurrentHashMap<>();

    public User findById(String userId){
        if(!userMap.containsKey(userId)){
            throw new UserDoesNotExist();
        }
        return userMap.get(userId);
    }

    public void save(User user){
        userMap.put(user.getUserId(), user);
    }
}
