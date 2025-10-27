package com.yash.shoppingapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Response DTO for user data returned to clients. Does not include password.
 */
@Data
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String role;
}
