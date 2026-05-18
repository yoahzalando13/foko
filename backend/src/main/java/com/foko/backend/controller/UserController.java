package com.foko.backend.controller;

import com.foko.backend.dto.UserPublicResponse;
import com.foko.backend.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserPublicResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/preferred")
    public List<UserPublicResponse> getUsersByMyPreference(Authentication auth) {
    String numero = auth.getName();
    return userService.getUsersByMyPreference(numero);
    }

    @GetMapping("/recommended")
    public List<UserPublicResponse> getRecommendedUsers(Authentication auth) {
        String numero = auth.getName();
        return userService.getRecommendedUsers(numero);
    }

}