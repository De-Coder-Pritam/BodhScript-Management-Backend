package com.pritam.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "admins")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // user name (login id) - unique
    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    // store bcrypt-hashed password only
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AdminRole role;

    // who created this admin (admin id), null for first bootstrap
    private Long createdBy;

    private Instant createdAt;

    // Secret question shown at registration fallback (store question plaintext)
    private String secretQuestion;

    // store hashed secret answer (NOT plaintext) — hash in service layer
    private String secretAnswerHash;
}

