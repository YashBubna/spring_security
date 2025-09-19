package com.example.library.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home"; // This returns the home.html Thymeleaf template
    }

    @GetMapping("/about")
    public String about() {
        return "about"; // This returns the about.html Thymeleaf template
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // This returns the custom login.html template
    }

    @GetMapping("/403")
    public String accessDenied() {
        return "403"; // This returns the access-denied template
    }
}