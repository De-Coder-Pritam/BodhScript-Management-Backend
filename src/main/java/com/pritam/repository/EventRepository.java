package com.pritam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pritam.entity.Event;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    @Query("SELECT e FROM Event e WHERE LOWER(e.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<Event> searchByTitle(@Param("title") String title);

    @Query("SELECT e FROM Event e WHERE e.dateOfEvent = :date")
    List<Event> searchByDate(@Param("date") LocalDate date);
    
    List<Event> findByDateOfEventAfter(LocalDate currentDate);

    List<Event> findByDateOfEventBefore(LocalDate currentDate);

    List<Event> findByDateOfEvent(LocalDate currentDate);

    @Query("SELECT e FROM Event e WHERE LOWER(e.venue) LIKE LOWER(CONCAT('%', :venue, '%'))")
    List<Event> searchByVenue(@Param("venue") String venue);

    @Query("""
           SELECT e FROM Event e
           WHERE LOWER(e.winner1Name) LIKE LOWER(CONCAT('%', :name, '%'))
              OR LOWER(e.winner2Name) LIKE LOWER(CONCAT('%', :name, '%'))
              OR LOWER(e.winner3Name) LIKE LOWER(CONCAT('%', :name, '%'))
           """)
    List<Event> searchByWinnerName(@Param("name") String name);
    
 // 🔍 Search by winner RegId
    @Query("""
        SELECT e FROM Event e 
        WHERE e.winner1RegId = :regId 
           OR e.winner2RegId = :regId 
           OR e.winner3RegId = :regId
    """)
    List<Event> findByWinnerRegId(@Param("regId") String regId);
}
