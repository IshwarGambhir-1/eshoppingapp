package com.yash.shoppingapp.model;

import com.yash.shoppingapp.enums.Role;
import jakarta.persistence.*;
import lombok.*;

/**
 * User entity with hashed password.
 */
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    /**
     * Hashed password. Never return this field in API responses.
     */
    private String password;
}
