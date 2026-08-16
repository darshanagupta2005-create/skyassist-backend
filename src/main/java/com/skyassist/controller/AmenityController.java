package com.skyassist.controller;

import com.skyassist.service.AmenityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AmenityController {

    private final AmenityService amenityService;

    public AmenityController(AmenityService amenityService) {
        this.amenityService = amenityService;
    }

    @GetMapping("/amenity")
    public List<Map<String, Object>> findAmenity(@RequestParam String type) {
        return amenityService.findAmenities(type);
    }

    @PostMapping("/ask")
    public Map<String, Object> ask(@RequestBody Map<String, Object> payload) {
        String question = (String) payload.getOrDefault("question", "");
        return Map.of(
            "response", "Here are the details for your request: " + question,
            "markers", List.of(),
            "route", List.of()
        );
    }

    // ADD THIS METHOD TO HANDLE GET /api/flight
    @GetMapping("/flight")
    public Map<String, Object> getFlight(@RequestParam(defaultValue = "SQ 423") String flightNumber) {
        return Map.of(
            "flightNumber", flightNumber,
            "airline", "Singapore Airlines",
            "status", "On Time",
            "gate", "B7",
            "terminal", "T3",
            "departureTime", "14:30",
            "arrivalTime", "18:45"
        );
    }
}