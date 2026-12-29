
package com.example.event.demo.event.manager.repository;

import com.example.event.demo.event.manager.entity.Event;
import com.example.event.demo.event.manager.entity.EventStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    // Search events by name
    List<Event> findByEventNameContainingIgnoreCase(String eventName);

    // Filter events by category
    List<Event> findByCategoryIgnoreCase(String category);

    // Filter events by status
    List<Event> findByStatus(EventStatus status);

    // Find upcoming events
    List<Event> findByEventDateAfterOrderByEventDateAsc(
            LocalDateTime currentDate
    );

    // Find events by venue
    List<Event> findByVenueContainingIgnoreCase(String venue);

    // Count events by status
    long countByStatus(EventStatus status);

    // Search event name or venue
    @Query("""
        SELECT e FROM Event e
        WHERE LOWER(e.eventName) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(e.venue) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    List<Event> searchEvents(@Param("keyword") String keyword);
}
