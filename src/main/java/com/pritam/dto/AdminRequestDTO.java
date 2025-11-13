package com.pritam.dto;

import com.pritam.entity.AdminRole;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminRequestDTO {

    @NotBlank
    private String username;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;

    // role can be provided by admin creator — service should validate
    private AdminRole role;

    // Only required for the bootstrap / secret-question path:
    private String secretQuestion;
    private String secretAnswer; // will be hashed in service
}
