package com.pritam.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "event_images")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long imageId;

    // This will later be used to store the file name or path
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
}
