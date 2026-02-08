package com.practicens.ns.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class WebController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Welcome");
        model.addAttribute("message", "Welcome to the Spring Boot Thymeleaf App!");
        return "home";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "About Us");
        model.addAttribute("description", "This is a demo Spring Boot application using Thymeleaf.");
        model.addAttribute("features", List.of(
                "REST API with random JSON",
                "Thymeleaf templating",
                "Clean MVC architecture"
        ));
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("title", "Contact");
        model.addAttribute("currentTime", LocalDateTime.now());
        return "contact";
    }
}
