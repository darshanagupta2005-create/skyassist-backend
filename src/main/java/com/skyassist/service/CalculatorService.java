package com.skyassist.service;

import org.springframework.stereotype.Service;

@Service

public class CalculatorService {


    public double calculateWalkingTime(double baseTime, String pace) {

        double multiplier = switch (pace.toUpperCase()) {
            case "ELDERLY" -> 1.5;
            case "WHEELCHAIR" -> 1.7;
            default -> 1.0;
        };

        return baseTime * multiplier;
    }

}