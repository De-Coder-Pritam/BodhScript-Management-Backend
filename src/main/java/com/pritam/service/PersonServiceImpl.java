package com.pritam.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.pritam.dto.PersonRequestDTO;
import com.pritam.dto.PersonResponseDTO;
import com.pritam.entity.Person;
import com.pritam.exception.ResourceNotFoundException;
import com.pritam.mapper.PersonMapper;
import com.pritam.repository.PersonRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public PersonResponseDTO createPerson(PersonRequestDTO dto) {
        Person person = PersonMapper.toEntity(dto);
        return PersonMapper.toDTO(personRepository.save(person));
    }

    @Override
    public PersonResponseDTO getPersonById(Long regId) {
        Person person = personRepository.findById(regId)
                .orElseThrow(() -> new ResourceNotFoundException("Person not found with Reg ID: " + regId));
        return PersonMapper.toDTO(person);
    }

    @Override
    public List<PersonResponseDTO> getAllPersons() {
        return personRepository.findAll()
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PersonResponseDTO updatePerson(Long regId, PersonRequestDTO dto) {
        Person existing = personRepository.findById(regId)
                .orElseThrow(() -> new ResourceNotFoundException("Person not found with Reg ID: " + regId));

        // Update fields
        existing.setName(dto.getName());
        existing.setGender(dto.getGender());
        existing.setDob(dto.getDob());
        existing.setAddress(dto.getAddress());
        existing.setMobile(dto.getMobile());
        existing.setEmail(dto.getEmail());
        existing.setPersonClass(dto.getPersonClass());
        existing.setSemester(dto.getSemester());
        existing.setTotalProjects(dto.getTotalProjects());
        existing.setLiveProjects(dto.getLiveProjects());
        existing.setSpecialization(dto.getSpecialization());
        existing.setTechnicalSubjects(dto.getTechnicalSubjects());
        existing.setFrontendTechnologies(dto.getFrontendTechnologies());
        existing.setBackendTechnologies(dto.getBackendTechnologies());

        return PersonMapper.toDTO(personRepository.save(existing));
    }

    @Override
    public void deletePerson(Long regId) {
        Person person = personRepository.findById(regId)
                .orElseThrow(() -> new ResourceNotFoundException("Person not found with Reg ID: " + regId));
        personRepository.delete(person);
    }
}
