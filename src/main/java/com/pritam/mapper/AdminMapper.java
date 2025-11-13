package com.pritam.mapper;

import com.pritam.dto.AdminRequestDTO;
import com.pritam.dto.AdminResponseDTO;
import com.pritam.entity.Admin;
import java.time.Instant;

public class AdminMapper {

    public static Admin toEntity(AdminRequestDTO dto) {
        if (dto == null) return null;
        return Admin.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                // do NOT set password here (service must set hashed password)
                .role(dto.getRole() == null ? null : dto.getRole())
                .secretQuestion(dto.getSecretQuestion())
                // do NOT set secretAnswerHash here (service must hash)
                .createdAt(Instant.now())
                .build();
    }

    public static AdminResponseDTO toResponse(Admin admin) {
        if (admin == null) return null;
        return AdminResponseDTO.builder()
                .id(admin.getId())
                .username(admin.getUsername())
                .email(admin.getEmail())
                .role(admin.getRole())
                .createdBy(admin.getCreatedBy())
                .createdAt(admin.getCreatedAt())
                .build();
    }
}
