package com.skyassist.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class AmenityService {

    public List<Map<String, Object>> findAmenities(String type) {

        List<Map<String, Object>> amenities = new ArrayList<>();

        if (type.equalsIgnoreCase("coffee")) {

            amenities.add(Map.of(
                    "name", "Airport Coffee",
                    "type", "coffee",
                    "location", "Near Gate B6",
                    "distance", "50 meters",
                    "direction", "On your right"
            ));

            amenities.add(Map.of(
                    "name", "Cafe Express",
                    "type", "coffee",
                    "location", "Near Gate B9",
                    "distance", "120 meters",
                    "direction", "Continue straight"
            ));
        }

        if (type.equalsIgnoreCase("restroom")) {

            amenities.add(Map.of(
                    "name", "Airport Restroom",
                    "type", "restroom",
                    "location", "Near Gate B8",
                    "distance", "80 meters",
                    "direction", "On your left"
            ));
        }

        if (type.equalsIgnoreCase("food")) {

            amenities.add(Map.of(
                    "name", "Food Court",
                    "type", "food",
                    "location", "Near Gate B10",
                    "distance", "150 meters",
                    "direction", "Continue straight"
            ));
        }

        return amenities;
    }
}