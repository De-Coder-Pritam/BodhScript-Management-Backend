package com.pritam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pritam.entity.Person;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    // Search by name (case-insensitive)
    List<Person> findByNameContainingIgnoreCase(String name);

    // Search by specialization
    List<Person> findBySpecializationContainingIgnoreCase(String specialization);

    // Search by gender
    List<Person> findByGenderIgnoreCase(String gender);

    // Search by class
    List<Person> findByPersonClassIgnoreCase(String personClass);

    // 🔍 Custom search by front end/back end/technical lists (these use LIKE internally)
    List<Person> findByFrontendTechnologiesContainingIgnoreCase(String tech);
    List<Person> findByBackendTechnologiesContainingIgnoreCase(String tech);
    List<Person> findByTechnicalSubjectsContainingIgnoreCase(String subject);
}
