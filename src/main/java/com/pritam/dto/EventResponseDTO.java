package com.pritam.dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventResponseDTO {

    private Long eventId;
    private String title;
    private LocalDate dateOfEvent;
    private LocalTime time;
    private String venue;
    private Integer totalParticipants;

    private String winner1RegId;
    private String winner1Name;
    private String winner2RegId;
    private String winner2Name;
    private String winner3RegId;
    private String winner3Name;
    private String registrationUrl;

    // single image URL
    private String imageUrl;
}
