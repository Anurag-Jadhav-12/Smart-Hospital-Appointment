package com.hack.platform.register;

import com.hack.platform.register.dto.EventTeamRegistrationResponse;
import com.hack.platform.register.dto.RegisterTeamToEventResponse;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventTeamRegistrationController {

  private final EventTeamRegistrationService service;

  public EventTeamRegistrationController(EventTeamRegistrationService service) {
    this.service = service;
  }

  @PostMapping("/{eventId}/teams/{teamId}/register")
  public ResponseEntity<RegisterTeamToEventResponse> registerTeam(
      @PathVariable String eventId,
      @PathVariable String teamId
  ) {
    return ResponseEntity.ok(service.registerTeam(eventId, teamId));
  }

  @GetMapping("/{eventId}/registrations")
  public ResponseEntity<List<EventTeamRegistrationResponse>> listRegistrations(@PathVariable String eventId) {
    return ResponseEntity.ok(service.listByEvent(eventId));
  }
}