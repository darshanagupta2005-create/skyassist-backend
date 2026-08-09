package com.skyassist.controller;

import com.skyassist.model.LoginRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        return "Welcome " + request.getPassengerName()
                + "! Your flight is " + request.getFlightNumber();
    }
}