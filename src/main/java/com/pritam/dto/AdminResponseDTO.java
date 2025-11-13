package com.pritam.dto;

import com.pritam.entity.AdminRole;
import lombok.*;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminResponseDTO {
    private Long id;
    private String username;
    private String email;
    private AdminRole role;
    private Long createdBy;
    private Instant createdAt;
    // Do NOT include password or secretAnswer
}
