package com.pritam.entity;


import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "persons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Person {

    @Id
    @Column(name = "reg_id", nullable = false, unique = true)
    private Long regId;

    private String name;
    private String gender;

    @Column(name = "dob")
    private String dob;

    private String address;
    private String mobile;
    private String email;
    private String personClass;
    private Integer semester;

    @Column(name = "total_projects")
    private Integer totalProjects;

    @Column(name = "live_projects")
    private Integer liveProjects;

    private String specialization;

    // ---------- NEW IMPLEMENTATION BELOW ----------

    // List of core technical subjects (like DSA, DBMS, OS)
    @ElementCollection
    @CollectionTable(
        name = "person_technical_subjects",
        joinColumns = @JoinColumn(name = "reg_id")
    )
    @Column(name = "subject")
    private List<String> technicalSubjects;

    // Front end technologies (like HTML, CSS, JavaScript, React)
    @ElementCollection
    @CollectionTable(
        name = "person_frontend_tech",
        joinColumns = @JoinColumn(name = "reg_id")
    )
    @Column(name = "frontend_technology")
    private List<String> frontendTechnologies;

    // Back end technologies (like Java, Spring Boot, Django)
    @ElementCollection
    @CollectionTable(
        name = "person_backend_tech",
        joinColumns = @JoinColumn(name = "reg_id")
    )
    @Column(name = "backend_technology")
    private List<String> backendTechnologies;
}
