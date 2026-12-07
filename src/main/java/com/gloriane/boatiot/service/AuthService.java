package com.gloriane.boatiot.service;

import com.gloriane.boatiot.dto.LoginRequest;
import com.gloriane.boatiot.dto.LoginResponse;
import com.gloriane.boatiot.entity.AppUser;
import com.gloriane.boatiot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtService jwt;

    public LoginResponse login(LoginRequest req) {
        AppUser user = users.findByUsername(req.username())
                .filter(u -> encoder.matches(req.password(), u.getPassword()))
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));
        return new LoginResponse(
                jwt.generateToken(user.getUsername(), user.getRole()),
                user.getUsername(),
                user.getRole());
    }
}
