package com.pritam.dto;


import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PersonRequestDTO {

    @NotNull(message = "Registration ID is required")
    private Long regId;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotBlank(message = "Date of Birth is required")
    private String dob;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Mobile number is required")
    private String mobile;

    @Email(message = "Invalid email format")
    private String email;

    private String personClass;
    private Integer semester;

    @Min(0)
    private Integer totalProjects;

    @Min(0)
    private Integer liveProjects;

    private String specialization;

    // Lists to handle check box/multi-select inputs
    private List<String> technicalSubjects;
    private List<String> frontendTechnologies;
    private List<String> backendTechnologies;
}
