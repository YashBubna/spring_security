package com.example.library.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @GetMapping("/reports")
    public String getAdminReports() {
        // In a real application, you would generate and return a report view.
        return "admin/reports"; // Returns admin/reports.html
    }

    @GetMapping("/users")
    public String getAllUsers(Model model) {
        // Mock user data for the assignment
        List<String> userList = Arrays.asList("admin", "librarian", "student", "guest");
        model.addAttribute("users", userList);
        return "admin/users"; // Returns admin/users.html
    }
}