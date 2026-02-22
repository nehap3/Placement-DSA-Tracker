package com.neha.tracker.service;

import com.neha.tracker.model.User;
import com.neha.tracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email);

        if (user == null) {
            return null;
        }

        if (user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }

    public User loginOrRegisterGoogleUser(String email, String name) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            user = new User();
            user.setEmail(email);
            user.setName(name);
            user.setPassword(""); // Or a random secure placeholder
            userRepository.save(user);
        }
        return user;
    }

    public User linkLeetcodeUsername(String email, String leetcodeUsername) {
        User user = userRepository.findByEmail(email);
        if (user != null) {
            user.setLeetcodeUsername(leetcodeUsername);
            return userRepository.save(user);
        }
        return null;
    }
}