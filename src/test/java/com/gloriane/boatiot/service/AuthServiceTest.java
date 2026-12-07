package com.gloriane.boatiot.service;

import com.gloriane.boatiot.dto.LoginRequest;
import com.gloriane.boatiot.dto.LoginResponse;
import com.gloriane.boatiot.entity.AppUser;
import com.gloriane.boatiot.model.Role;
import com.gloriane.boatiot.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    UserRepository users;

    @Mock
    PasswordEncoder encoder;

    @Mock
    JwtService jwt;

    @InjectMocks
    AuthService service;

    private AppUser user(String username, String password) {
        AppUser u = new AppUser();
        u.setUsername(username);
        u.setPassword(password);
        u.setRole(Role.USER);
        return u;
    }

    @Test
    void login_returnsTokenOnValidCredentials() {
        AppUser u = user("admin", "hashed");
        when(users.findByUsername("admin")).thenReturn(Optional.of(u));
        when(encoder.matches("admin123", "hashed")).thenReturn(true);
        when(jwt.generateToken("admin", Role.USER)).thenReturn("mock-token");

        LoginResponse res = service.login(new LoginRequest("admin", "admin123"));

        assertThat(res.token()).isEqualTo("mock-token");
        assertThat(res.username()).isEqualTo("admin");
    }

    @Test
    void login_throwsOnWrongPassword() {
        AppUser u = user("admin", "hashed");
        when(users.findByUsername("admin")).thenReturn(Optional.of(u));
        when(encoder.matches("wrongpass", "hashed")).thenReturn(false);

        assertThatThrownBy(() -> service.login(new LoginRequest("admin", "wrongpass")))
                .isInstanceOf(BadCredentialsException.class);
    }

    @Test
    void login_throwsWhenUserNotFound() {
        when(users.findByUsername("unknown")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.login(new LoginRequest("unknown", "pass")))
                .isInstanceOf(BadCredentialsException.class);
    }
}
