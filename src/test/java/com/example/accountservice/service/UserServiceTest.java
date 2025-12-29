package com.example.accountservice.service;

import com.example.accountservice.domain.User;
import com.example.accountservice.exception.EmailAlreadyExistsException;
import com.example.accountservice.exception.UserNotFoundException;
import com.example.accountservice.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository userRepository;
    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserService(userRepository);
    }

    @Test
    void createUser_success() {
        when(userRepository.existsByEmail("test@mail.com")).thenReturn(false);
        when(userRepository.save(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User user = userService.createUser("Test", "test@mail.com");

        assertEquals("Test", user.getName());
        assertEquals("test@mail.com", user.getEmail());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void createUser_emailAlreadyExists() {
        when(userRepository.existsByEmail("test@mail.com")).thenReturn(true);

        assertThrows(
                EmailAlreadyExistsException.class,
                () -> userService.createUser("Test", "test@mail.com")
        );
    }

    @Test
    void getUserById_notFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> userService.getUserById(1L)
        );
    }

    @Test
    void deleteUser_notFound() {
        when(userRepository.existsById(1L)).thenReturn(false);

        assertThrows(
                UserNotFoundException.class,
                () -> userService.deleteUser(1L)
        );
    }
}
