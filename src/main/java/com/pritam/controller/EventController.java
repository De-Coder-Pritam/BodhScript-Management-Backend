package com.pritam.controller;

import com.pritam.dto.EventRequestDTO;
import com.pritam.dto.EventResponseDTO;
import com.pritam.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "Event Management", description = "APIs for creating and managing events")
@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EventController {

    private final EventService eventService;

    // ✅ Add new event
    @Operation(
            summary = "Add new event",
            description = "Uploads event details and single image to Cloudinary.",
            security = { @SecurityRequirement(name = "bearerAuth") },
            requestBody = @RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = MediaType.MULTIPART_FORM_DATA_VALUE,
                            schema = @Schema(implementation = EventRequestDTO.class)
                    )
            )
    )
    @PostMapping(path = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EventResponseDTO> addEvent(@Valid @ModelAttribute EventRequestDTO dto) throws IOException {
        EventResponseDTO created = eventService.addEvent(dto);
        return ResponseEntity.ok(created);
    }

    // ✅ Update existing event
    @Operation(
            summary = "Update existing event",
            description = "Updates event details and replaces image if new one is provided.",
            security = { @SecurityRequirement(name = "bearerAuth") },
            requestBody = @RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = MediaType.MULTIPART_FORM_DATA_VALUE,
                            schema = @Schema(implementation = EventRequestDTO.class)
                    )
            )
    )
    @PutMapping(path = "/update/{eventId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EventResponseDTO> updateEvent(
            @PathVariable("eventId") Long eventId,
            @Valid @ModelAttribute EventRequestDTO dto) throws IOException {
        EventResponseDTO updated = eventService.updateEvent(eventId, dto);
        return ResponseEntity.ok(updated);
    }

    // ✅ Get all events
    @GetMapping("/all")
    public ResponseEntity<List<EventResponseDTO>> getAll() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    // ✅ Get event by ID
    @GetMapping("/{eventId}")
    public ResponseEntity<EventResponseDTO> getById(@PathVariable("eventId") Long eventId) {
        return ResponseEntity.ok(eventService.getEventById(eventId));
    }

    // ✅ Delete event
    @DeleteMapping("/delete/{eventId}")
    public ResponseEntity<String> delete(@PathVariable("eventId") Long eventId) {
        eventService.deleteEvent(eventId);
        return ResponseEntity.ok("Event deleted successfully.");
    }
    
 // 🔍 Search by title
    @GetMapping("/search/title")
    public ResponseEntity<List<EventResponseDTO>> searchByTitle(@RequestParam("title") String title) {
        return ResponseEntity.ok(eventService.searchByTitle(title));
    }

    // 🔍 Search by date
    @GetMapping("/search/date")
    public ResponseEntity<List<EventResponseDTO>> searchByDate(
            @RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(eventService.searchByDate(date));
    }

    // 🔍 Search by venue
    @GetMapping("/search/venue")
    public ResponseEntity<List<EventResponseDTO>> searchByVenue(@RequestParam("venue") String venue) {
        return ResponseEntity.ok(eventService.searchByVenue(venue));
    }

    // 🔍 Search by winner name
    @GetMapping("/search/winner-name")
    public ResponseEntity<List<EventResponseDTO>> searchByWinnerName(@RequestParam("winnerName") String name) {
        return ResponseEntity.ok(eventService.searchByWinnerName(name));
    }

    // 🔍 Search by winner regId
    @GetMapping("/search/winner-id")
    public ResponseEntity<List<EventResponseDTO>> searchByWinnerRegId(@RequestParam("winnerId") String winnerId) {
        return ResponseEntity.ok(eventService.searchByWinnerRegId(winnerId));
    }

    // ✅ Get upcoming events
    @GetMapping("/upcoming")
    public ResponseEntity<List<EventResponseDTO>> getUpcomingEvents() {
        return ResponseEntity.ok(eventService.getUpcomingEvents());
    }

    // ✅ Get past events
    @GetMapping("/happened")
    public ResponseEntity<List<EventResponseDTO>> getHappenedEvents() {
        return ResponseEntity.ok(eventService.getHappenedEvents());
    }
}
