package com.example.jdbc_lazy_connections;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController 
@RequiredArgsConstructor 
public class RegistrationController {

    private final RegistrationService service;

    @GetMapping("/register/{userId}")
    public Customer register(@PathVariable Long userId) {
        return service.register(userId);
    }
    
}
