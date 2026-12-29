
package com.example.event.demo.event.manager.repository;

import com.example.event.demo.event.manager.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistrationRepository
        extends JpaRepository<Registration, Long> {

    List<Registration> findByEventId(Long eventId);

    long countByEventId(Long eventId);

    boolean existsByEventIdAndEmailIgnoreCase(
            Long eventId, String email);
}
