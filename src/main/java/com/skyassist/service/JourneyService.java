package com.skyassist.service;

import com.skyassist.model.JourneyResponse;
import com.skyassist.model.JourneyStep;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class JourneyService {

    private final CalculatorService calculatorService;

    public JourneyService(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    public JourneyResponse getJourney(String passengerPace) {

        double baseWalkingTime = 4.0;


        // Calculate personalized walking time
        double walkingTime = calculatorService.calculateWalkingTime(
                baseWalkingTime,
                passengerPace
        );

        // Step 1
        JourneyStep step1 = new JourneyStep();
        step1.setStepNumber(1);
        step1.setTitle("Check-in");
        step1.setDescription("Complete your airline check-in.");
        step1.setStatus("COMPLETED");

        // Step 2
        JourneyStep step2 = new JourneyStep();
        step2.setStepNumber(2);
        step2.setTitle("Security");
        step2.setDescription("Proceed to the security checkpoint.");
        step2.setStatus("CURRENT");

        // Step 3
        JourneyStep step3 = new JourneyStep();
        step3.setStepNumber(3);
        step3.setTitle("Gate");
        step3.setDescription("Walk to Gate B12.");
        step3.setStatus("UPCOMING");

        // Create journey response
        JourneyResponse response = new JourneyResponse();

        response.setFlightNumber("AI202");
        response.setTerminal("T2");
        response.setGate("B12");
        response.setWalkingTime(walkingTime);
        response.setSteps(Arrays.asList(step1, step2, step3));

        return response;
    }
}