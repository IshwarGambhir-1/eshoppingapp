package com.yash.shoppingapp.test;

import com.yash.shoppingapp.exception.NotFoundException;
import com.yash.shoppingapp.enums.Role;
import com.yash.shoppingapp.model.User;
import com.yash.shoppingapp.repository.UserRepository;
import com.yash.shoppingapp.serviceimpl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for UserServiceImpl.
 * Verifies user creation and update logic including password encoding and not-found handling.
 */
public class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Verifies that password is encoded and user is saved correctly.
     */
    @Test
    void createUser_shouldEncodePasswordAndSave() {
        User input = User.builder()
                .username("alice")
                .email("alice@example.com")
                .password("rawPass")
                .role(Role.USER)
                .build();

        User saved = User.builder()
                .id(1L)
                .username("alice")
                .email("alice@example.com")
                .password("encodedPass")
                .role(Role.USER)
                .build();

        when(passwordEncoder.encode("rawPass")).thenReturn("encodedPass");
        when(userRepository.save(any(User.class))).thenReturn(saved);

        User result = userService.create(input);

        assertEquals("encodedPass", result.getPassword());
        assertEquals("alice", result.getUsername());
        assertEquals(Role.USER, result.getRole());
        verify(userRepository).save(any(User.class));
    }

    /**
     * Verifies that update throws NotFoundException when user is missing.
     */
    @Test
    void update_userNotFound_shouldThrowException() {
        Long id = 99L;
        when(userRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> userService.update(id, new User()));
        verify(userRepository).findById(id);
        verify(userRepository, never()).save(any());
    }
}
