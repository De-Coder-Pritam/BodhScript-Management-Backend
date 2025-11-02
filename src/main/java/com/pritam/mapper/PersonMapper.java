package com.pritam.mapper;

import com.pritam.dto.PersonRequestDTO;
import com.pritam.dto.PersonResponseDTO;
import com.pritam.entity.Person;

public class PersonMapper {

    public static Person toEntity(PersonRequestDTO dto) {
        return Person.builder()
                .regId(dto.getRegId())
                .name(dto.getName())
                .gender(dto.getGender())
                .dob(dto.getDob())
                .address(dto.getAddress())
                .mobile(dto.getMobile())
                .email(dto.getEmail())
                .personClass(dto.getPersonClass())
                .semester(dto.getSemester())
                .totalProjects(dto.getTotalProjects())
                .liveProjects(dto.getLiveProjects())
                .specialization(dto.getSpecialization())
                .technicalSubjects(dto.getTechnicalSubjects())
                .frontendTechnologies(dto.getFrontendTechnologies())
                .backendTechnologies(dto.getBackendTechnologies())
                .build();
    }

    public static PersonResponseDTO toDTO(Person entity) {
        return PersonResponseDTO.builder()
                .regId(entity.getRegId())
                .name(entity.getName())
                .gender(entity.getGender())
                .dob(entity.getDob())
                .address(entity.getAddress())
                .mobile(entity.getMobile())
                .email(entity.getEmail())
                .personClass(entity.getPersonClass())
                .semester(entity.getSemester())
                .totalProjects(entity.getTotalProjects())
                .liveProjects(entity.getLiveProjects())
                .specialization(entity.getSpecialization())
                .technicalSubjects(entity.getTechnicalSubjects())
                .frontendTechnologies(entity.getFrontendTechnologies())
                .backendTechnologies(entity.getBackendTechnologies())
                .build();
    }
}

