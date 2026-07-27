package com.example.authservice.services;

import com.example.authservice.model.User;
import com.example.authservice.repository.userRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final userRepository userRepository;

    public UserService(userRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByEmail (String email) {

        //userrepo is an interface that will interact with the database
        return userRepository.findByEmail(email);


    }
}
