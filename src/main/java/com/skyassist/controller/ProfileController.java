package com.skyassist.controller;

import com.skyassist.model.UserProfile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProfileController {

    @GetMapping("/profile")
    public UserProfile getProfile() {

        UserProfile profile = new UserProfile();

        profile.setName("Riya");
        profile.setFlightNumber("AI202");
        profile.setTerminal("T2");
        profile.setGate("B12");
        profile.setAccessibilityPreference("Standard");
        profile.setLanguage("English");

        return profile;
    }
}