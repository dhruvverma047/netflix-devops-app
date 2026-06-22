package com.netflix.netflix_devops_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Netflix DevOps CI/CD Pipeline Working!";
    }
}