
package com.futuremap.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.futuremap.dto.LoginRequest;
import com.futuremap.dto.SignupRequest;
import com.futuremap.entity.User;
import com.futuremap.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public AuthService(UserRepository repo, BCryptPasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public String signup(SignupRequest req) {
        if (repo.existsByEmail(req.getEmail())) {
            return "Email already registered";
        }

        User user = new User();
        user.setName(req.getName());
        user.setEmail(req.getEmail());
        user.setPhoneNumber(req.getPhoneNumber());
        user.setPassword(encoder.encode(req.getPassword()));

        repo.save(user);
        return "Signup successful";
    }

    public String login(LoginRequest req) {
        User user = repo.findByEmail(req.getEmail()).orElse(null);

        if (user == null) return "User not found";
        if (!encoder.matches(req.getPassword(), user.getPassword())) return "Invalid password";

        return "Login successful";
    }
}
