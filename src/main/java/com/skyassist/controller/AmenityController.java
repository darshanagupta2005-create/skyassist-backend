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
        String question = ((String) payload.getOrDefault("question", "")).toLowerCase();

        if (question.contains("lounge")) {
            return Map.of(
                "response", "The Aurora Lounge on Level 3 accepts your KrisFlyer Gold membership. It is quiet right now with hot breakfast served until 11:00.",
                "steps", List.of(
                    "Take the escalator beside the Sky Food Court to Level 3",
                    "Turn right after the art installation",
                    "Scan your boarding pass at the lounge reception"
                ),
                "markers", List.of(
                    Map.of("id", "m1", "kind", "you", "label", "You are here", "x", 22, "y", 68),
                    Map.of("id", "m9", "kind", "lounge", "label", "Aurora Lounge", "x", 82, "y", 20)
                ),
                "route", List.of(
                    Map.of("x", 22, "y", 68),
                    Map.of("x", 55, "y", 40),
                    Map.of("x", 82, "y", 20)
                ),
                "estimatedTime", "7 min",
                "distance", "540 m"
            );
        }

        if (question.contains("charging") || question.contains("power") || question.contains("battery")) {
            return Map.of(
                "response", "Charging Pods are 70 metres ahead in the central seating zone. Each pod has USB-C, wireless charging, and universal sockets.",
                "steps", List.of(
                    "Walk straight past the information desk",
                    "The charging pods are in the central seating zone"
                ),
                "markers", List.of(
                    Map.of("id", "m1", "kind", "you", "label", "You are here", "x", 22, "y", 68),
                    Map.of("id", "m8", "kind", "charging", "label", "Charging Pods", "x", 47, "y", 62)
                ),
                "route", List.of(
                    Map.of("x", 22, "y", 68),
                    Map.of("x", 35, "y", 65),
                    Map.of("x", 47, "y", 62)
                ),
                "estimatedTime", "1 min",
                "distance", "70 m"
            );
        }

        if (question.contains("coffee") || question.contains("starbucks") || question.contains("cafe")) {
            return Map.of(
                "response", "The nearest coffee shop is Starbucks in Concourse A. Walk straight for 120 metres, then turn left at the information desk.",
                "steps", List.of(
                    "Walk straight for 120 metres",
                    "Turn left at the information desk",
                    "Starbucks is on your right, opposite Gate A6"
                ),
                "markers", List.of(
                    Map.of("id", "m1", "kind", "you", "label", "You are here", "x", 22, "y", 68),
                    Map.of("id", "m2", "kind", "coffee", "label", "Starbucks", "x", 40, "y", 46)
                ),
                "route", List.of(
                    Map.of("x", 22, "y", 68),
                    Map.of("x", 31, "y", 60),
                    Map.of("x", 40, "y", 46)
                ),
                "estimatedTime", "3 min",
                "distance", "120 m"
            );
        }

        if (question.contains("restroom") || question.contains("toilet") || question.contains("washroom")) {
            return Map.of(
                "response", "The nearest accessible restroom is Restrooms A4, just past the duty-free walkway on your right.",
                "steps", List.of(
                    "Head south along Concourse A for 60 metres",
                    "Pass the duty-free walkway on your right",
                    "Restrooms A4 are immediately after the water refill station"
                ),
                "markers", List.of(
                    Map.of("id", "m1", "kind", "you", "label", "You are here", "x", 22, "y", 68),
                    Map.of("id", "m5", "kind", "restroom", "label", "Restrooms A4", "x", 33, "y", 82)
                ),
                "route", List.of(
                    Map.of("x", 22, "y", 68),
                    Map.of("x", 27, "y", 76),
                    Map.of("x", 33, "y", 82)
                ),
                "estimatedTime", "2 min",
                "distance", "90 m"
            );
        }

        if (question.contains("gate") || question.contains("boarding")) {
            return Map.of(
                "response", "Gate A12 is at the far end of Concourse A. Boarding opens at 19:35 and gate closes 15 minutes before departure.",
                "steps", List.of(
                    "Walk east along Concourse A past the Sky Food Court",
                    "Take the moving walkway for 300 metres",
                    "Keep right at the A10–A14 junction",
                    "Gate A12 will be on your left"
                ),
                "markers", List.of(
                    Map.of("id", "m1", "kind", "you", "label", "You are here", "x", 22, "y", 68),
                    Map.of("id", "m10", "kind", "gate", "label", "Gate A12", "x", 88, "y", 58)
                ),
                "route", List.of(
                    Map.of("x", 22, "y", 68),
                    Map.of("x", 45, "y", 60),
                    Map.of("x", 70, "y", 62),
                    Map.of("x", 88, "y", 58)
                ),
                "estimatedTime", "8 min",
                "distance", "620 m"
            );
        }

        // Generic intelligent fallback
        return Map.of(
            "response", "I've processed your query about: \"" + question + "\". For detailed assistance, please visit the Information Counter at Concourse A.",
            "steps", List.of(
                "Proceed to the central concourse area",
                "Look for the main Information Desk beside Gate A8"
            ),
            "markers", List.of(
                Map.of("id", "m1", "kind", "you", "label", "You are here", "x", 22, "y", 68)
            ),
            "route", List.of(
                Map.of("x", 22, "y", 68),
                Map.of("x", 31, "y", 60),
                Map.of("x", 40, "y", 46)
            ),
            "estimatedTime", "3 min",
            "distance", "150 m"
        );
    }
}