package com.pritam.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDTO {
    private String token;
    private String tokenType; // e.g., "Bearer"
    private Long expiresIn;   // millis or seconds
    private Long adminId;
}

