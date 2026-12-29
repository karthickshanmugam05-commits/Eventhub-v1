
package com.example.event.demo.event.manager.service;

import com.example.event.demo.event.manager.entity.Event;
import com.example.event.demo.event.manager.entity.EventStatus;
import com.example.event.demo.event.manager.repository.EventRepository;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Event not found with ID: " + id));
    }

    public Event createEvent(Event event) {
        if (event.getCapacity() == null || event.getCapacity() < 1) {
            throw new IllegalArgumentException("Capacity must be at least 1");
        }

        event.setAvailableSeats(event.getCapacity());
        return eventRepository.save(event);
    }

    public Event updateEvent(Long id, Event updatedEvent) {
        Event existingEvent = getEventById(id);

        existingEvent.setEventName(updatedEvent.getEventName());
        existingEvent.setDescription(updatedEvent.getDescription());
        existingEvent.setEventDate(updatedEvent.getEventDate());
        existingEvent.setVenue(updatedEvent.getVenue());
        existingEvent.setCategory(updatedEvent.getCategory());
        existingEvent.setCapacity(updatedEvent.getCapacity());

        return eventRepository.save(existingEvent);
    }

    public void deleteEvent(Long id) {
        Event event = getEventById(id);
        eventRepository.delete(event);
    }

    public List<Event> searchEvents(String keyword) {
        return eventRepository.searchEvents(keyword);
    }

    public List<Event> getEventsByCategory(String category) {
        return eventRepository.findByCategoryIgnoreCase(category);
    }

    public List<Event> getEventsByStatus(EventStatus status) {
        return eventRepository.findByStatus(status);
    }

    public List<Event> getUpcomingEvents() {
        return eventRepository.findByEventDateAfterOrderByEventDateAsc(
                LocalDateTime.now()
        );
    }

    public long getEventCount() {
        return eventRepository.count();
    }

    public long getUpcomingEventCount() {
        return eventRepository.countByStatus(EventStatus.UPCOMING);
    }
}
