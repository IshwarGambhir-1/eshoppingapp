package com.yash.shoppingapp.dto;

import lombok.Builder;
import lombok.Data;

/**
 * DTO for creating/updating a user. Contains raw password provided by client.
 */
@Data
@Builder
public class UserCreateRequest {
    private String username;
    private String email;
    private String password;
    private String role; // "USER" or "ADMIN"
}
