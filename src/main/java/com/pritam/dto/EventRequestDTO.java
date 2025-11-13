package com.pritam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    private LocalDate dateOfEvent;
    private String time; // keep as String for easier Swagger multipart handling
    private String venue;
    private Integer totalParticipants;

    private String winner1RegId;
    private String winner1Name;
    private String winner2RegId;
    private String winner2Name;
    private String winner3RegId;
    private String winner3Name;
    private String registrationUrl;

    // single image only
    private MultipartFile image;
}
