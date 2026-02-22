package com.neha.tracker.controller;

import com.neha.tracker.model.User;
import com.neha.tracker.model.GoogleLoginRequest;
import com.neha.tracker.model.LeetcodeLinkRequest;
import com.neha.tracker.security.JwtUtil;
import com.neha.tracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.registerUser(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User logged = userService.loginUser(user.getEmail(), user.getPassword());

        if (logged == null) {
            return "Invalid credentials";
        }

        return JwtUtil.generateToken(logged.getEmail());
    }

    @GetMapping("/profile")
    public String profile(@RequestHeader("Authorization") String token) {

        token = token.substring(7);
        String email = JwtUtil.extractEmail(token);

        return "Welcome " + email;
    }

    @GetMapping("/debug")
    public String debug(@RequestHeader Map<String, String> headers) {
        return headers.toString();
    }

    @PostMapping("/google-login")
    public ResponseEntity<?> googleLogin(@RequestBody GoogleLoginRequest request) {
        try {
            String token = request.getToken();
            String url = "https://oauth2.googleapis.com/tokeninfo?id_token=" + token;

            RestTemplate restTemplate = new RestTemplate();
            @SuppressWarnings("unchecked")
            Map<String, Object> googleUserInfo = restTemplate.getForObject(url, Map.class);

            if (googleUserInfo == null || !googleUserInfo.containsKey("email")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Google token");
            }

            String email = (String) googleUserInfo.get("email");
            String name = (String) googleUserInfo.get("name");

            User user = userService.loginOrRegisterGoogleUser(email, name);
            String jwt = JwtUtil.generateToken(user.getEmail());

            return ResponseEntity.ok(jwt);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Google authentication failed");
        }
    }

    @PostMapping("/link-leetcode")
    public ResponseEntity<?> linkLeetcode(
            @RequestHeader("Authorization") String token,
            @RequestBody LeetcodeLinkRequest request) {
        try {
            token = token.substring(7); // Remove "Bearer " prefix
            String email = JwtUtil.extractEmail(token);

            User updatedUser = userService.linkLeetcodeUsername(email, request.getLeetcodeUsername());

            if (updatedUser != null) {
                return ResponseEntity.ok("LeetCode linked successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid token");
        }
    }

}