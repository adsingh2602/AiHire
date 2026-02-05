package com.aihire.platform.auth.service;

import com.aihire.platform.auth.dto.*;
import com.aihire.platform.auth.security.JwtUtil;
import com.aihire.platform.user.entity.Role;
import com.aihire.platform.user.entity.User;
import com.aihire.platform.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.valueOf(request.role()));

        userRepository.save(user);

        return new AuthResponse(
                jwtUtil.generateToken(user.getId(), user.getRole().name())
        );
    }

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return new AuthResponse(
                jwtUtil.generateToken(user.getId(), user.getRole().name())
        );
    }
}
