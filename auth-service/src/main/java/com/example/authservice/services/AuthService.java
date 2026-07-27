package com.example.authservice.services;

import com.example.authservice.dto.AuthRequestDto;
import com.example.authservice.model.User;
import com.example.authservice.repository.userRepository;
import com.example.authservice.util.JwtUtil;
import io.jsonwebtoken.JwtException;
import org.aspectj.apache.bcel.classfile.Module;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class AuthService {

    private UserService userService;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;
    public AuthService(UserService userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userService = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil= jwtUtil;
    }

    public Optional<String> authenticate (AuthRequestDto authRequestDto) {
        //here we return a valid token to the user if there exist one
        //first find the email
        //verify the encrypted password
        //generate token with mail and pass and return to user
        Optional<String> token = userService.findByEmail(authRequestDto.getEmail())
                .filter(e -> passwordEncoder.matches(authRequestDto.getPassword(),e.getPassword()))
                .map(e -> jwtUtil.generateToken(authRequestDto.getPassword(),authRequestDto.getEmail()))
                ;
        return token;


    }
    public boolean validateToken(String token) {
        try{
            jwtUtil.validateToken(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

}
