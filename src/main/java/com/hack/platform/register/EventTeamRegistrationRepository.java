package com.hack.platform.register;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventTeamRegistrationRepository extends JpaRepository<EventTeamRegistration, Long> {
  Optional<EventTeamRegistration> findByEventIdAndTeamId(String eventId, String teamId);
  List<EventTeamRegistration> findByEventId(String eventId);
}