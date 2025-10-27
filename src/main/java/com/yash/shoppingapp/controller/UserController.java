package com.yash.shoppingapp.controller;

import com.yash.shoppingapp.dto.UserCreateRequest;
import com.yash.shoppingapp.dto.UserResponse;
import com.yash.shoppingapp.model.User;
import com.yash.shoppingapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller exposing CRUD operations for User.
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    private void requireAdmin(String roleHeader) {
        if (!"ADMIN".equalsIgnoreCase(roleHeader)) {
            throw new IllegalArgumentException("Admin role required");
        }
    }

    /**
     * Create a new user. Accepts raw password and role string.
     */
    @PostMapping
    public ResponseEntity<UserResponse> create(@RequestBody UserCreateRequest req) {
        User u = User.builder()
                .username(req.getUsername())
                .email(req.getEmail())
                .role(req.getRole() == null ? null : Enum.valueOf(com.yash.shoppingapp.enums.Role.class, req.getRole()))
                .password(req.getPassword())
                .build();
        User created = userService.create(u);
        UserResponse resp = new UserResponse(created.getId(), created.getUsername(), created.getEmail(),
                created.getRole() == null ? null : created.getRole().name());
        return ResponseEntity.ok(resp);
    }

    /**
     * List users.
     */
    @GetMapping
    public ResponseEntity<List<UserResponse>> list() {
        List<UserResponse> list = userService.listAll().stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername(), u.getEmail(), u.getRole() == null ? null : u.getRole().name()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    /**
     * Get user by id.
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> get(@PathVariable Long id) {
        User u = userService.getById(id);
        UserResponse resp = new UserResponse(u.getId(), u.getUsername(), u.getEmail(), u.getRole() == null ? null : u.getRole().name());
        return ResponseEntity.ok(resp);
    }

    /**
     * Update user. Admin only.
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@RequestHeader(value = "X-ROLE", required = false) String roleHeader,
                                               @PathVariable Long id,
                                               @RequestBody UserCreateRequest req) {
        requireAdmin(roleHeader);
        User u = User.builder()
                .username(req.getUsername())
                .email(req.getEmail())
                .role(req.getRole() == null ? null : Enum.valueOf(com.yash.shoppingapp.enums.Role.class, req.getRole()))
                .password(req.getPassword())
                .build();
        User updated = userService.update(id, u);
        UserResponse resp = new UserResponse(updated.getId(), updated.getUsername(), updated.getEmail(),
                updated.getRole() == null ? null : updated.getRole().name());
        return ResponseEntity.ok(resp);
    }

    /**
     * Delete user. Admin only.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@RequestHeader(value = "X-ROLE", required = false) String roleHeader,
                                       @PathVariable Long id) {
        requireAdmin(roleHeader);
        userService.delete(id);
        return ResponseEntity.ok().build();
    }
}
