package com.pritam.service;


import java.util.List;


import com.pritam.dto.PersonRequestDTO;
import com.pritam.dto.PersonResponseDTO;


public interface PersonService {
	PersonResponseDTO createPerson(PersonRequestDTO dto);
    PersonResponseDTO getPersonById(Long regId);
    List<PersonResponseDTO> getAllPersons();
    PersonResponseDTO updatePerson(Long regId, PersonRequestDTO dto);
    void deletePerson(Long regId);
}
