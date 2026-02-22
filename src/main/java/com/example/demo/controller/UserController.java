package com.example.demo.controller;

import com.example.demo.dto.UserCreateDto;
import com.example.demo.dto.UserResponseDto;
import com.example.demo.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/users")
public class UserController {

    private List<User> users = new ArrayList<>();
    private long currentId = 1;

    // 1. ПОЛУЧИТЬ ВСЕХ ПОЛЬЗОВАТЕЛЕЙ
    @GetMapping
    public List<UserResponseDto> getAllUsers() {
        List<UserResponseDto> result = new ArrayList<>();

        for (User user : users) {
            UserResponseDto dto = new UserResponseDto(user.getId(), user.getName(), user.getEmail());
            result.add(dto);
        }
        return result;
    }

    // 2. ПОЛУЧИТЬ ПОЛЬЗОВАТЕЛЯ ПО ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                UserResponseDto dto = new UserResponseDto(user.getId(), user.getName(), user.getEmail());
                return ResponseEntity.ok(dto);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // 3. СОЗДАТЬ ПОЛЬЗОВАТЕЛЯ
    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserCreateDto dto) {
        User newUser = new User();
        newUser.setId(currentId++); // Назначаем ID и увеличиваем счетчик для следующего
        newUser.setName(dto.getName());
        newUser.setEmail(dto.getEmail());

        users.add(newUser);

        UserResponseDto response = new UserResponseDto(newUser.getId(), newUser.getName(), newUser.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 4. ОБНОВИТЬ ПОЛЬЗОВАТЕЛЯ
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @RequestBody UserCreateDto dto) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                user.setName(dto.getName());
                user.setEmail(dto.getEmail());

                UserResponseDto response = new UserResponseDto(user.getId(), user.getName(), user.getEmail());
                return ResponseEntity.ok(response);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // 5. УДАЛИТЬ ПОЛЬЗОВАТЕЛЯ
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                users.remove(i);
                return ResponseEntity.noContent().build();
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}