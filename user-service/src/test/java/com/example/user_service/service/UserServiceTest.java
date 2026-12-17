package com.example.user_service.service;

import com.example.user_service.dto.UserRequestDto;
import com.example.user_service.dto.UserResponseDto;
import com.example.user_service.entity.User;
import com.example.user_service.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void createUser_savesAndReturnsDto() {
        UserRequestDto request = new UserRequestDto("Alice", "alice@example.com", "123 Main St", 750, 60000);
        User saved = buildUser(1L, "Alice", "alice@example.com", "123 Main St", 750, 60000);

        when(userRepository.save(any(User.class))).thenReturn(saved);

        UserResponseDto result = userService.createUser(request);

        assertEquals(1L, result.id());
        assertEquals("Alice", result.name());
        assertEquals("alice@example.com", result.email());
        assertEquals("123 Main St", result.address());
        assertEquals(750, result.creditScore());
        assertEquals(60000, result.salary());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void getUserById_returnsDto_whenFound() {
        User user = buildUser(1L, "Alice", "alice@example.com", "123 Main St", 750, 60000);
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        UserResponseDto result = userService.getUserById(1L);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("Alice", result.name());
        assertEquals(750, result.creditScore());
        assertEquals(60000, result.salary());
    }

    @Test
    void getUserById_returnsNull_whenNotFound() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(userService.getUserById(99L));
    }

    @Test
    void updateUser_updatesAndReturnsDto_whenFound() {
        User existing = buildUser(1L, "Alice", "alice@example.com", "Old St", 700, 50000);
        UserRequestDto request = new UserRequestDto("Alice Updated", "new@example.com", "New St", 780, 80000);

        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(userRepository.save(existing)).thenReturn(existing);

        UserResponseDto result = userService.updateUser(1L, request);

        assertNotNull(result);
        assertEquals("Alice Updated", result.name());
        assertEquals("new@example.com", result.email());
        assertEquals("New St", result.address());
        assertEquals(780, result.creditScore());
        assertEquals(80000, result.salary());
    }

    @Test
    void updateUser_returnsNull_whenNotFound() {
        UserRequestDto request = new UserRequestDto("Alice", "alice@example.com", "123 Main St", 750, 60000);
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(userService.updateUser(99L, request));
        verify(userRepository, never()).save(any());
    }

    @Test
    void deleteUser_returnsTrue_whenExists() {
        when(userRepository.existsById(1L)).thenReturn(true);

        assertTrue(userService.deleteUser(1L));
        verify(userRepository).deleteById(1L);
    }

    @Test
    void deleteUser_returnsFalse_whenNotExists() {
        when(userRepository.existsById(99L)).thenReturn(false);

        assertFalse(userService.deleteUser(99L));
        verify(userRepository, never()).deleteById(any());
    }

    private User buildUser(Long id, String name, String email, String address, int creditScore, double salary) {
        User user = new User();
        user.setId(id);
        user.setName(name);
        user.setEmail(email);
        user.setAddress(address);
        user.setCreditScore(creditScore);
        user.setSalary(salary);
        return user;
    }
}
