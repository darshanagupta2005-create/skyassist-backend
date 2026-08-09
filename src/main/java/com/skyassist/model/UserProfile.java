package com.skyassist.model;

public class UserProfile {

    private String name;
    private String flightNumber;
    private String terminal;
    private String gate;
    private String accessibilityPreference;
    private String language;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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

    public String getAccessibilityPreference() {
        return accessibilityPreference;
    }

    public void setAccessibilityPreference(String accessibilityPreference) {
        this.accessibilityPreference = accessibilityPreference;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}