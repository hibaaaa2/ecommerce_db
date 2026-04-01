package com.klu.service;

import com.klu.model.Customer;
import com.klu.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository userRepository;

    public CustomerService(CustomerRepository userRepository) {
        this.userRepository = userRepository;
    }

    // SIGNUP
    public Customer registerUser(Customer user) {
        return userRepository.save(user);
    }

    // LOGIN
    public Customer login(String email, String password) {
        Customer user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}