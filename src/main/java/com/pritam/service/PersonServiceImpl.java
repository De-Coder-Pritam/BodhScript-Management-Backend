package com.pritam.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.pritam.dto.PersonRequestDTO;
import com.pritam.dto.PersonResponseDTO;
import com.pritam.entity.Person;
import com.pritam.exception.ResourceAlreadyExistsException;
import com.pritam.exception.ResourceNotFoundException;
import com.pritam.mapper.PersonMapper;
import com.pritam.repository.PersonRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    // =========================
    // CRUD Operations
    // =========================
    @Override
    public PersonResponseDTO createPerson(PersonRequestDTO dto) {
    	if (dto.getRegId() != null && personRepository.existsById(dto.getRegId())) {
            throw new ResourceAlreadyExistsException("Person with ID " + dto.getRegId() + " already exists!");
        }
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

    // =========================
    // Search Operations
    // =========================
    @Override
    public List<PersonResponseDTO> searchByName(String name) {
        return personRepository.searchByName(name)
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PersonResponseDTO> searchBySpecialization(String specialization) {
        return personRepository.searchBySpecialization(specialization)
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PersonResponseDTO> searchByGender(String gender) {
        return personRepository.findByGenderIgnoreCase(gender)
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PersonResponseDTO> searchByClass(String personClass) {
        return personRepository.findByPersonClassIgnoreCase(personClass)
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PersonResponseDTO> searchByTechnicalSubject(String subject) {
        return personRepository.searchByTechnicalSubject(subject)
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PersonResponseDTO> searchByFrontendTechnology(String tech) {
        return personRepository.searchByFrontendTechnology(tech)
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PersonResponseDTO> searchByBackendTechnology(String tech) {
        return personRepository.searchByBackendTechnology(tech)
                .stream()
                .map(PersonMapper::toDTO)
                .collect(Collectors.toList());
    }
}
