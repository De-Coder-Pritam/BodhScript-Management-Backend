package com.pritam.mapper;

import com.pritam.dto.EventRequestDTO;
import com.pritam.dto.EventResponseDTO;
import com.pritam.entity.Event;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Component
public class EventMapper {

    public Event toEntity(EventRequestDTO dto) {
        // Default time = 12:00 (noon) or change as needed
        LocalTime defaultTime = LocalTime.of(12, 0);
        LocalTime parsedTime = defaultTime;

        if (dto.getTime() != null && !dto.getTime().isEmpty()) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm[:ss]");
                parsedTime = LocalTime.parse(dto.getTime(), formatter);
            } catch (DateTimeParseException e) {
                // fallback to default
                parsedTime = defaultTime;
            }
        }

        return Event.builder()
                .title(dto.getTitle())
                .dateOfEvent(dto.getDateOfEvent())
                .time(parsedTime)
                .venue(dto.getVenue())
                .registrationUrl(dto.getRegistrationUrl())
                .totalParticipants(dto.getTotalParticipants())
                .winner1RegId(dto.getWinner1RegId())
                .winner1Name(dto.getWinner1Name())
                .winner2RegId(dto.getWinner2RegId())
                .winner2Name(dto.getWinner2Name())
                .winner3RegId(dto.getWinner3RegId())
                .winner3Name(dto.getWinner3Name())
                .build();
    }

    public EventResponseDTO toDTO(Event event) {
        return EventResponseDTO.builder()
                .eventId(event.getEventId())
                .title(event.getTitle())
                .dateOfEvent(event.getDateOfEvent())
                .time(event.getTime())
                .venue(event.getVenue())
                .registrationUrl(event.getRegistrationUrl())
                .totalParticipants(event.getTotalParticipants())
                .winner1RegId(event.getWinner1RegId())
                .winner1Name(event.getWinner1Name())
                .winner2RegId(event.getWinner2RegId())
                .winner2Name(event.getWinner2Name())
                .winner3RegId(event.getWinner3RegId())
                .winner3Name(event.getWinner3Name())
                .imageUrl(event.getImageUrl())
                .build();
    }
}

