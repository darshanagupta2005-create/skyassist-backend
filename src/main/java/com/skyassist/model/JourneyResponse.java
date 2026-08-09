package com.skyassist.model;

import java.util.List;

public class JourneyResponse {

    private String flightNumber;
    private String terminal;
    private String gate;
    private List<JourneyStep> steps;
    private double walkingTime;

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getTerminal() {
        return terminal;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }

    public String getGate() {
        return gate;
    }

    public void setGate(String gate) {
        this.gate = gate;
    }

    public List<JourneyStep> getSteps() {
        return steps;
    }

    public void setSteps(List<JourneyStep> steps) {
        this.steps = steps;
    }
    public double getWalkingTime() {
        return walkingTime;
    }

    public void setWalkingTime(double walkingTime) {
        this.walkingTime = walkingTime;
    }
}
