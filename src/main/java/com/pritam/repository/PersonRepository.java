package com.pritam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pritam.entity.Person;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

	 // ✅ Name search (case-insensitive, matches any part of full name)
    @Query("SELECT p FROM Person p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Person> searchByName(@Param("keyword") String keyword);

    // ✅ Specialization search (case-insensitive, matches any word)
    @Query("SELECT p FROM Person p WHERE LOWER(p.specialization) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Person> searchBySpecialization(@Param("keyword") String keyword);

    // Search by gender
    List<Person> findByGenderIgnoreCase(String gender);

    // Search by class
    List<Person> findByPersonClassIgnoreCase(String personClass);

 // 🔍 Custom case-insensitive search for frontend technologies
    @Query("SELECT p FROM Person p JOIN p.frontendTechnologies f WHERE LOWER(f) LIKE LOWER(CONCAT('%', :tech, '%'))")
    List<Person> searchByFrontendTechnology(@Param("tech") String tech);

    // 🔍 Custom case-insensitive search for backend technologies
    @Query("SELECT p FROM Person p JOIN p.backendTechnologies b WHERE LOWER(b) LIKE LOWER(CONCAT('%', :tech, '%'))")
    List<Person> searchByBackendTechnology(@Param("tech") String tech);

    // 🔍 Custom case-insensitive search for technical subjects
    @Query("SELECT p FROM Person p JOIN p.technicalSubjects t WHERE LOWER(t) LIKE LOWER(CONCAT('%', :subject, '%'))")
    List<Person> searchByTechnicalSubject(@Param("subject") String subject);
}
