package com.incidentintel.backend.auth;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.incidentintel.backend.user.User;
import com.incidentintel.backend.user.UserRepository;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void duplicateEmailIsRejectedAndNothingIsSaved() {
        when(userRepository.findByEmail("a@x.com"))
                .thenReturn(Optional.of(new User("a@x.com", "old-hash")));
        RegisterRequest request = new RegisterRequest("A@x.com", "test-pass-123");

        assertThrows(EmailAlreadyExistsException.class,
                () -> authService.register(request));

        verify(userRepository, never()).save(any(User.class));
    }

        @Test
    void newUserIsSavedWithCleanEmailAndHashedPassword() {
        when(passwordEncoder.encode("test-pass-123")).thenReturn("hashed");
        when(userRepository.save(any(User.class)))
                .thenAnswer(call -> call.getArgument(0));

        UserResponse response = authService.register(
                new RegisterRequest("  A@x.com ", "test-pass-123"));

        assertEquals("a@x.com", response.email());
        verify(userRepository).save(
                argThat((User user) -> "hashed".equals(user.getPasswordHash())));
    }
}