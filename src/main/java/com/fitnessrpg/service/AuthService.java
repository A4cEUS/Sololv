package com.fitnessrpg.service;

import com.fitnessrpg.config.JwtUtil;
import com.fitnessrpg.dto.request;
import com.fitnessrpg.dto.response;
import com.fitnessrpg.entity.User;
import com.fitnessrpg.exception.ApiException;
import com.fitnessrpg.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public response.AuthResponse register(request.RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ApiException("Email already exists", HttpStatus.CONFLICT);
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");
        user.setLevel(1);
        user.setExp(0);
        user.setExpToNext(100); // level 1 * 100
        user.setStrength(1);
        user.setAgility(1);
        user.setVitality(1);
        user.setIntelligence(1);
        user.setStreak(0);

        User savedUser = userRepository.save(user);

        String token = jwtUtil.generateToken(savedUser.getEmail());
        response.AuthResponse response = new response.AuthResponse();
        response.setToken(token);
        response.setEmail(savedUser.getEmail());
        return response;
    }

    public response.AuthResponse login(request.LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ApiException("Invalid credentials", HttpStatus.UNAUTHORIZED));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ApiException("Invalid credentials", HttpStatus.UNAUTHORIZED);
        }

        String token = jwtUtil.generateToken(user.getEmail());
        response.AuthResponse response = new response.AuthResponse();
        response.setToken(token);
        response.setEmail(user.getEmail());
        return response;
    }
}
