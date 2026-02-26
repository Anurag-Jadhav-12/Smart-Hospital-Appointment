package com.hack.platform.register;

import com.hack.platform.common.IdGeneratorService;
import com.hack.platform.event.EventRepository;
import com.hack.platform.team.TeamRepository;
import com.hack.platform.register.dto.EventTeamRegistrationResponse;
import com.hack.platform.register.dto.RegisterTeamToEventResponse;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventTeamRegistrationService {

  private final EventTeamRegistrationRepository repository;
  private final EventRepository eventRepository;
  private final TeamRepository teamRepository;
  private final IdGeneratorService idGeneratorService;

  public EventTeamRegistrationService(
      EventTeamRegistrationRepository repository,
      EventRepository eventRepository,
      TeamRepository teamRepository,
      IdGeneratorService idGeneratorService
  ) {
    this.repository = repository;
    this.eventRepository = eventRepository;
    this.teamRepository = teamRepository;
    this.idGeneratorService = idGeneratorService;
  }

  private String nextRegistrationId() {
    return idGeneratorService.next("EVENT", "REG", 6);
  }

  @Transactional
  public RegisterTeamToEventResponse registerTeam(String eventId, String teamId) {
    eventRepository.findByEventId(eventId)
        .orElseThrow(() -> new IllegalArgumentException("Event not found: " + eventId));

    teamRepository.findByTeamId(teamId)
        .orElseThrow(() -> new IllegalArgumentException("Team not found: " + teamId));

    repository.findByEventIdAndTeamId(eventId, teamId).ifPresent(r -> {
      throw new IllegalArgumentException("Team already registered for this event");
    });

    EventTeamRegistration r = new EventTeamRegistration();
    r.setRegistrationId(nextRegistrationId());
    r.setEventId(eventId);
    r.setTeamId(teamId);
    repository.save(r);

    return new RegisterTeamToEventResponse(r.getRegistrationId());
  }

  public List<EventTeamRegistrationResponse> listByEvent(String eventId) {
    return repository.findByEventId(eventId)
        .stream()
        .map(r -> new EventTeamRegistrationResponse(r.getRegistrationId(), r.getEventId(), r.getTeamId(), r.getRegisteredAt()))
        .toList();
  }
}