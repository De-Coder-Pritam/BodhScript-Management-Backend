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
    public ResponseEntity<PersonResponseDTO> getPersonById(@PathVariable Long regId) {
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
            @PathVariable Long regId,
            @Valid @RequestBody PersonRequestDTO personRequestDTO
    ) {
        PersonResponseDTO updatedPerson = personService.updatePerson(regId, personRequestDTO);
        return ResponseEntity.ok(updatedPerson);
    }

    // ✅ Delete person by ID
    @DeleteMapping("/{regId}")
    public ResponseEntity<String> deletePerson(@PathVariable Long regId) {
        personService.deletePerson(regId);
        return ResponseEntity.ok("Person deleted successfully.");
    }
}

