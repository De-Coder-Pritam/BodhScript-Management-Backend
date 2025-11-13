package com.pritam.service;

import com.pritam.dto.EventRequestDTO;
import com.pritam.dto.EventResponseDTO;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public interface EventService {
    EventResponseDTO addEvent(EventRequestDTO eventRequestDTO) throws IOException;
    EventResponseDTO updateEvent(Long eventId, EventRequestDTO eventRequestDTO) throws IOException;
    List<EventResponseDTO> getAllEvents();
    EventResponseDTO getEventById(Long id);
    void deleteEvent(Long id);
    
    // 🔍 Search methods
    List<EventResponseDTO> searchByTitle(String title);

    List<EventResponseDTO> searchByDate(LocalDate date);

    List<EventResponseDTO> searchByVenue(String venue);

    List<EventResponseDTO> searchByWinnerName(String name);

    List<EventResponseDTO> searchByWinnerRegId(String regId);

    // Upcoming & Past events
    List<EventResponseDTO> getUpcomingEvents();

    List<EventResponseDTO> getHappenedEvents();
}
