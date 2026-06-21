package com.generaluz.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/AdminController")
public class AdminController {

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("active", "dashboard");
        return "admin_dashboard";
    }

    @PostMapping
    public String dashboardPost(Model model) {
        return dashboard(model);
    }
}
