package com.smartagenda.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/freelancer")
public class FreelancerController {

    @GetMapping("/freelancer")
    @PreAuthorize("hasRole('FREELANCER')")
    public String freelancerOnly() {
        return "Hello Freelancer";
    }
}