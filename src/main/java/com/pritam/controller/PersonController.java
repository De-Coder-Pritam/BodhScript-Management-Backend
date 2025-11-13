package com.pritam.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pritam.dto.PersonRequestDTO;
import com.pritam.dto.PersonResponseDTO;
import com.pritam.service.PersonService;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PersonController {

    private final PersonService personService;

    // ✅ Create a new Person
    @PostMapping
    public ResponseEntity<PersonResponseDTO> createPerson(@Valid @RequestBody PersonRequestDTO personRequestDTO) {
        PersonResponseDTO createdPerson = personService.createPerson(personRequestDTO);
        return ResponseEntity.ok(createdPerson);
    }

    // ✅ Get Person by ID
    @GetMapping("/{regId}")
    public ResponseEntity<PersonResponseDTO> getPersonById(@PathVariable("regId") Long regId) {
        PersonResponseDTO person = personService.getPersonById(regId);
        return ResponseEntity.ok(person);
    }

    // ✅ Get all persons
    @GetMapping
    public ResponseEntity<List<PersonResponseDTO>> getAllPersons() {
        List<PersonResponseDTO> persons = personService.getAllPersons();
        return ResponseEntity.ok(persons);
    }

    // ✅ Update person by ID
    @PutMapping("/{regId}")
    public ResponseEntity<PersonResponseDTO> updatePerson(
            @PathVariable("regId") Long regId,
            @Valid @RequestBody PersonRequestDTO personRequestDTO
    ) {
        PersonResponseDTO updatedPerson = personService.updatePerson(regId, personRequestDTO);
        return ResponseEntity.ok(updatedPerson);
    }

    // ✅ Delete person by ID
    @DeleteMapping("/{regId}")
    public ResponseEntity<String> deletePerson(@PathVariable("regId") Long regId) {
        personService.deletePerson(regId);
        return ResponseEntity.ok("Person deleted successfully.");
    }

    // 🔍 ============================
    // SEARCH FUNCTIONALITY
    // ============================

    // 🔹 Search by name
    @GetMapping("/search/by-name")
    public ResponseEntity<List<PersonResponseDTO>> searchByName(@RequestParam("name") String name) {
        return ResponseEntity.ok(personService.searchByName(name));
    }

    // 🔹 Search by specialization
    @GetMapping("/search/by-specialization")
    public ResponseEntity<List<PersonResponseDTO>> searchBySpecialization(@RequestParam("specialization") String specialization) {
        return ResponseEntity.ok(personService.searchBySpecialization(specialization));
    }

    // 🔹 Search by gender
    @GetMapping("/search/by-gender")
    public ResponseEntity<List<PersonResponseDTO>> searchByGender(@RequestParam("gender") String gender) {
        return ResponseEntity.ok(personService.searchByGender(gender));
    }

    // 🔹 Search by class
    @GetMapping("/search/by-class")
    public ResponseEntity<List<PersonResponseDTO>> searchByClass(@RequestParam("class") String personClass) {
        return ResponseEntity.ok(personService.searchByClass(personClass));
    }

    // 🔹 Search by technical subject
    @GetMapping("/search/by-subject")
    public ResponseEntity<List<PersonResponseDTO>> searchBySubject(@RequestParam("subject") String subject) {
        return ResponseEntity.ok(personService.searchByTechnicalSubject(subject));
    }

    // 🔹 Search by front end technology
    @GetMapping("/search/by-frontend")
    public ResponseEntity<List<PersonResponseDTO>> searchByFrontendTech(@RequestParam("frontTech") String tech) {
        return ResponseEntity.ok(personService.searchByFrontendTechnology(tech));
    }

    // 🔹 Search by back end technology
    @GetMapping("/search/by-backend")
    public ResponseEntity<List<PersonResponseDTO>> searchByBackendTech(@RequestParam("backTech") String tech) {
        return ResponseEntity.ok(personService.searchByBackendTechnology(tech));
    }
}
