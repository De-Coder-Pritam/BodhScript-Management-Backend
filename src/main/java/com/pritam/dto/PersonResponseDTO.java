package com.pritam.dto;


import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonResponseDTO {

    private Long regId;
    private String name;
    private String gender;
    private String dob;
    private String address;
    private String mobile;
    private String email;
    private String personClass;
    private Integer semester;
    private Integer totalProjects;
    private Integer liveProjects;
    private String specialization;

    private List<String> technicalSubjects;
    private List<String> frontendTechnologies;
    private List<String> backendTechnologies;
}

