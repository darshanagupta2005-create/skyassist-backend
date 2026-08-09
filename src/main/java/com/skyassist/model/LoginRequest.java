package com.skyassist.model;

public class LoginRequest {

    private String email;
    private String password;
    private String passengerName;
    private String flightNumber;
    private String accessibilityPreference;
    private String language;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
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