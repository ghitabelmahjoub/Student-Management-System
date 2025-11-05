package com.example.demo.mapper;

import com.example.demo.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    
    public User mapToUser(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole("USER");
        return user;
    }
    
    public boolean validateUser(User user, String password) {
        return user != null && user.getPassword().equals(password);
    }
}