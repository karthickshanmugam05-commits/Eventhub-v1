
package com.example.event.demo.event.manager.controller;

import com.example.event.demo.event.manager.entity.Registration;
import com.example.event.demo.event.manager.service.RegistrationService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(
            RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @PostMapping("/{eventId}")
    public ResponseEntity<Registration> registerParticipant(
            @PathVariable Long eventId,
            @RequestBody Map<String, String> request) {

        Registration registration =
                registrationService.registerParticipant(
                        eventId,
                        request.get("participantName"),
                        request.get("email")
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(registration);
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<Registration>> getRegistrations(
            @PathVariable Long eventId) {

        return ResponseEntity.ok(
                registrationService.getRegistrationsByEvent(eventId)
        );
    }
}
