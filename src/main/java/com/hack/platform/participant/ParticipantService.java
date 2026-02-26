package com.hack.platform.participant;

import com.hack.platform.participant.dto.ParticipantResponse;
import com.hack.platform.participant.dto.RegisterParticipantRequest;
import com.hack.platform.participant.dto.RegisterParticipantResponse;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ParticipantService {

  private final ParticipantRepository participantRepository;

  public ParticipantService(ParticipantRepository participantRepository) {
    this.participantRepository = participantRepository;
  }

  private String generateParticipantId() {
    // e.g. PART-7F3A91
    String shortId = UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase();
    return "PART-" + shortId;
  }

  @Transactional
  public RegisterParticipantResponse register(RegisterParticipantRequest req) {
    String email = req.getEmail().toLowerCase().trim();
    if (participantRepository.existsByEmail(email)) {
      throw new RuntimeException("Email already registered");
    }

    Participant p = new Participant();
    p.setParticipantId(generateParticipantId());
    p.setName(req.getName().trim());
    p.setEmail(email);
    p.setPhone(req.getPhone() == null ? null : req.getPhone().trim());
    p.setCollege(req.getCollege() == null ? null : req.getCollege().trim());

    participantRepository.save(p);
    return new RegisterParticipantResponse(p.getParticipantId());
  }

  @Transactional(readOnly = true)
  public ParticipantResponse getByParticipantId(String participantId) {
    Participant p = participantRepository
        .findByParticipantId(participantId)
        .orElseThrow(() -> new RuntimeException("Participant not found"));

    return new ParticipantResponse(
        p.getParticipantId(),
        p.getName(),
        p.getEmail(),
        p.getPhone(),
        p.getCollege()
    );
  }

  @Transactional(readOnly = true)
  public List<ParticipantResponse> list() {
    return participantRepository.findAll().stream()
        .map(p -> new ParticipantResponse(
            p.getParticipantId(),
            p.getName(),
            p.getEmail(),
            p.getPhone(),
            p.getCollege()
        ))
        .toList();
  }
}