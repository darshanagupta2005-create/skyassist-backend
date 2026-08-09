package com.skyassist.controller;

import com.skyassist.service.CalculatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CalculatorController {

    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    @GetMapping("/walking-time")
    public double getWalkingTime(
            @RequestParam double baseTime,
            @RequestParam String pace) {

        return calculatorService.calculateWalkingTime(baseTime, pace);
    }
}