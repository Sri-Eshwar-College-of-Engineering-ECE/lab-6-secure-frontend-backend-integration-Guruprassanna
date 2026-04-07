package com.example.auth.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    @GetMapping("/secure")
    public String secure() {
        return "Protected Data 🔐";
    }
}