package com.pritam.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.pritam.dto.EventRequestDTO;
import com.pritam.dto.EventResponseDTO;
import com.pritam.entity.Event;
import com.pritam.exception.ResourceNotFoundException;
import com.pritam.mapper.EventMapper;
import com.pritam.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;
    private final Cloudinary cloudinary;

    @Override
    public EventResponseDTO addEvent(EventRequestDTO dto) throws IOException {
        String imageUrl = null;
        if (dto.getImage() != null && !dto.getImage().isEmpty()) {
            imageUrl = uploadToCloudinary(dto.getImage());
        }

        Event event = eventMapper.toEntity(dto);
        event.setImageUrl(imageUrl);
        Event saved = eventRepository.save(event);
        return eventMapper.toDTO(saved);
    }


    @Override
    public EventResponseDTO updateEvent(Long eventId, EventRequestDTO dto) throws IOException {
        Event existingEvent = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

        // Use mapper to convert DTO → Entity
        Event updatedEvent = eventMapper.toEntity(dto);

        // Preserve database ID (and any other immutable fields)
        updatedEvent.setEventId(existingEvent.getEventId());

        // Handle new image upload if provided
        if (dto.getImage() != null && !dto.getImage().isEmpty()) {
            String newImageUrl = uploadToCloudinary(dto.getImage());
            updatedEvent.setImageUrl(newImageUrl);
        } else {
            // keep the existing image if no new one uploaded
            updatedEvent.setImageUrl(existingEvent.getImageUrl());
        }

        Event saved = eventRepository.save(updatedEvent);
        return eventMapper.toDTO(saved);
    }

    @Override
    public List<EventResponseDTO> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(eventMapper::toDTO)
                .toList();
    }

    @Override
    public EventResponseDTO getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
        return eventMapper.toDTO(event);
    }

    @Override
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new ResourceNotFoundException("Event not found with id: " + id);
        }
        eventRepository.deleteById(id);
    }

    private String uploadToCloudinary(org.springframework.web.multipart.MultipartFile file) throws IOException {
        Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.asMap(
                "folder", "bodhscript"
        ));
        return uploadResult.get("secure_url").toString();
    }
    
    @Override
    public List<EventResponseDTO> searchByTitle(String title) {
        return eventRepository.searchByTitle(title)
                .stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventResponseDTO> searchByDate(LocalDate date) {
        return eventRepository.searchByDate(date)
                .stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventResponseDTO> searchByVenue(String venue) {
        return eventRepository.searchByVenue(venue)
                .stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventResponseDTO> searchByWinnerName(String name) {
        return eventRepository.searchByWinnerName(name)
                .stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventResponseDTO> searchByWinnerRegId(String regId) {
        return eventRepository.findByWinnerRegId(regId)
                .stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventResponseDTO> getUpcomingEvents() {
        LocalDate today = LocalDate.now();
        return eventRepository.findByDateOfEventAfter(today)
                .stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventResponseDTO> getHappenedEvents() {
        LocalDate today = LocalDate.now();
        return eventRepository.findByDateOfEventBefore(today)
                .stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
    }
}
