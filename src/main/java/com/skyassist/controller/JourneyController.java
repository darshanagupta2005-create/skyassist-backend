package com.skyassist.controller;

import com.skyassist.model.JourneyResponse;
import com.skyassist.service.JourneyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class JourneyController {

    private final JourneyService journeyService;

    public JourneyController(JourneyService journeyService) {
        this.journeyService = journeyService;
    }

    @GetMapping("/journey")
    public JourneyResponse getJourney(
            @RequestParam(defaultValue = "STANDARD") String pace) {

        return journeyService.getJourney(pace);
    }
}