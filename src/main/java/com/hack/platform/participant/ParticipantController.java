package com.hack.platform.participant;

import com.hack.platform.participant.dto.ParticipantResponse;
import com.hack.platform.participant.dto.RegisterParticipantRequest;
import com.hack.platform.participant.dto.RegisterParticipantResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

  private final ParticipantService participantService;

  public ParticipantController(ParticipantService participantService) {
    this.participantService = participantService;
  }

  @PostMapping("/register")
  public ResponseEntity<RegisterParticipantResponse> register(@Valid @RequestBody RegisterParticipantRequest req) {
    return ResponseEntity.ok(participantService.register(req));
  }

  @GetMapping("/{participantId}")
  public ResponseEntity<ParticipantResponse> get(@PathVariable String participantId) {
    return ResponseEntity.ok(participantService.getByParticipantId(participantId));
  }

  @GetMapping
  public ResponseEntity<List<ParticipantResponse>> list() {
    return ResponseEntity.ok(participantService.list());
  }
}