package com.app.payload.dto;

import com.app.domain.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    private Long id;

    private String username;

    private String email;

    private String password;

    private String phone;

    private String fullName;

    private UserRole role;

    private LocalDateTime lastLogin;

}
