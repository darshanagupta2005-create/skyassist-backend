package com.skyassist.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class FlightController {

    private static final String API_KEY = "73cc8d069fc93204819cf6ff45f0164f";

    @GetMapping("/flight")
    public Map<String, Object> getLiveFlight(@RequestParam(defaultValue = "SQ423") String flightNumber) {
        String cleanFlight = flightNumber.replaceAll("\\s+", "").toUpperCase();
        String url = "http://api.aviationstack.com/v1/flights?access_key=" 
                     + API_KEY + "&flight_iata=" + cleanFlight;

        try {
            RestTemplate restTemplate = new RestTemplate();
            Map<String, Object> apiResult = restTemplate.getForObject(url, Map.class);
            List<Map<String, Object>> data = (List<Map<String, Object>>) apiResult.get("data");

            if (data != null && !data.isEmpty()) {
                Map<String, Object> flightData = data.get(0);
                Map<String, Object> departure = (Map<String, Object>) flightData.get("departure");
                Map<String, Object> arrival = (Map<String, Object>) flightData.get("arrival");
                Map<String, Object> airline = (Map<String, Object>) flightData.get("airline");

                return Map.of(
                    "flightNumber", flightNumber,
                    "airline", airline != null && airline.get("name") != null ? airline.get("name").toString() : "Airline",
                    "from", departure != null ? departure.getOrDefault("iata", "SIN") + " · " + departure.getOrDefault("airport", "Origin") : "SIN",
                    "to", arrival != null ? arrival.getOrDefault("iata", "DXB") + " · " + arrival.getOrDefault("airport", "Destination") : "DXB",
                    "terminal", departure != null && departure.get("terminal") != null ? departure.get("terminal").toString() : "3",
                    "gate", departure != null && departure.get("gate") != null ? departure.get("gate").toString() : "A12",
                    "status", flightData.getOrDefault("flight_status", "On Time"),
                    "departureTime", departure != null && departure.get("scheduled") != null ? departure.get("scheduled").toString() : "14:30",
                    "arrivalTime", arrival != null && arrival.get("scheduled") != null ? arrival.get("scheduled").toString() : "18:45"
                );
            }
        } catch (Exception e) {
            System.err.println("Live API fetch failed, falling back gracefully: " + e.getMessage());
        }

        // Default fallback if rate limit is reached or flight is inactive
        return Map.of(
            "flightNumber", flightNumber,
            "airline", "Singapore Airlines",
            "from", "SIN · Changi T3",
            "to", "DXB · Dubai Intl",
            "terminal", "3",
            "gate", "A12",
            "status", "On Time",
            "departureTime", "14:30",
            "arrivalTime", "18:45"
        );
    }
}