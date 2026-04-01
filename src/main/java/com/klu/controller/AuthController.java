package com.klu.controller;

import com.klu.model.Customer;
import com.klu.service.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final CustomerService service;

    public AuthController(CustomerService service) {
        this.service = service;
    }

    @PostMapping("/signup")
    public Customer signup(@RequestBody Customer user) {
        return service.registerUser(user);
    }

    @PostMapping("/login")
    public Customer login(@RequestBody Customer user) {
        return service.login(user.getEmail(), user.getPassword());
    }
}