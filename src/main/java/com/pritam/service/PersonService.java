package com.pritam.service;

import java.util.List;

import com.pritam.dto.PersonRequestDTO;
import com.pritam.dto.PersonResponseDTO;

public interface PersonService {

    // CRUD Operations
    PersonResponseDTO createPerson(PersonRequestDTO dto);
    PersonResponseDTO getPersonById(Long regId);
    List<PersonResponseDTO> getAllPersons();
    PersonResponseDTO updatePerson(Long regId, PersonRequestDTO dto);
    void deletePerson(Long regId);

    // 🔍 Search Operations
    List<PersonResponseDTO> searchByName(String name);
    List<PersonResponseDTO> searchBySpecialization(String specialization);
    List<PersonResponseDTO> searchByGender(String gender);
    List<PersonResponseDTO> searchByClass(String personClass);
    List<PersonResponseDTO> searchByTechnicalSubject(String subject);
    List<PersonResponseDTO> searchByFrontendTechnology(String tech);
    List<PersonResponseDTO> searchByBackendTechnology(String tech);
}
