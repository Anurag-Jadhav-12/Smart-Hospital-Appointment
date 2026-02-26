package com.hack.platform.participant;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipantRepository extends JpaRepository<Participant, Long> {
  Optional<Participant> findByParticipantId(String participantId);
  boolean existsByEmail(String email);
}