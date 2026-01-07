package com.example.SkillForgeBackend.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {


    @GetMapping("/me")
    public Authentication currentUser(Authentication authentication) {
        return authentication;
    }

    
    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/student")
    public String studentAccess() {
        return "Hello STUDENT";
    }

  
    @PreAuthorize("hasRole('INSTRUCTOR')")
    @GetMapping("/instructor")
    public String instructorAccess() {
        return "Hello INSTRUCTOR";
    }

   
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String adminAccess() {
        return "Hello ADMIN";
    }
}
