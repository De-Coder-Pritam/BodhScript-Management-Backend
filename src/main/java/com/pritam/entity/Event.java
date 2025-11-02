package com.pritam.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EventImage> images;
}
