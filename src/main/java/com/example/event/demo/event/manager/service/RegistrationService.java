
package com.example.event.demo.event.manager.service;

import com.example.event.demo.event.manager.entity.Event;
import com.example.event.demo.event.manager.entity.Registration;
import com.example.event.demo.event.manager.repository.EventRepository;
import com.example.event.demo.event.manager.repository.RegistrationRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final EmailService emailService;

    public RegistrationService(
            RegistrationRepository registrationRepository,
            EventRepository eventRepository,
            EmailService emailService) {

        this.registrationRepository = registrationRepository;
        this.eventRepository = eventRepository;
        this.emailService = emailService;
    }

    @Transactional
    public Registration registerParticipant(
            Long eventId, String participantName, String email) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new RuntimeException("Event not found"));

        if (participantName == null || participantName.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if (registrationRepository.existsByEventIdAndEmailIgnoreCase(
                eventId, email.trim())) {
            throw new IllegalArgumentException(
                    "This email is already registered for this event");
        }

        if (event.getAvailableSeats() == null
                || event.getAvailableSeats() <= 0) {
            throw new IllegalArgumentException(
                    "Sorry, this event is fully booked");
        }

        if (event.getStatus() == null
                || event.getStatus().name().equals("CANCELLED")
                || event.getStatus().name().equals("COMPLETED")) {
            throw new IllegalArgumentException(
                    "Registration is not available for this event");
        }

        event.setAvailableSeats(event.getAvailableSeats() - 1);
        eventRepository.save(event);

        Registration registration = new Registration();
        registration.setParticipantName(participantName.trim());
        registration.setEmail(email.trim());
        registration.setEvent(event);
        registration.setRegistrationDate(LocalDateTime.now());

        Registration savedRegistration =
                registrationRepository.save(registration);

        emailService.sendRegistrationConfirmation(
                savedRegistration.getEmail(),
                savedRegistration.getParticipantName(),
                event.getEventName(),
                savedRegistration.getId()
        );

        return savedRegistration;
    }

    public List<Registration> getRegistrationsByEvent(Long eventId) {
        return registrationRepository.findByEventId(eventId);
    }
}
