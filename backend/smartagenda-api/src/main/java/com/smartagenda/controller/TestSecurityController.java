package com.smartagenda.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestSecurityController {

    @GetMapping("/freelancer")
    @PreAuthorize("hasRole('FREELANCER')")
    public String freelancerOnly() {
        return "Hello Freelancer";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminOnly() {
        return "Hello Admin";
    }
}