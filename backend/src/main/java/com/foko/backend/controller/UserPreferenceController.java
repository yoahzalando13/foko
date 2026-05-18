package com.foko.backend.controller;

import com.foko.backend.dto.UserPreferenceRequest;
import com.foko.backend.dto.UserPreferenceResponse;
import com.foko.backend.service.UserPreferenceService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/preferences")
@CrossOrigin(origins = "http://localhost:5173")
public class UserPreferenceController {

    private final UserPreferenceService userPreferenceService;

    public UserPreferenceController(UserPreferenceService userPreferenceService) {
        this.userPreferenceService = userPreferenceService;
    }

    @PostMapping
    public UserPreferenceResponse savePreference(
            Authentication auth,
            @RequestBody UserPreferenceRequest request
    ) {
        String numero = auth.getName();
        return userPreferenceService.savePreference(numero, request);
    }
}