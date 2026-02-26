package com.hack.platform.team;

import com.hack.platform.team.dto.RegisterTeamRequest;
import com.hack.platform.team.dto.RegisterTeamResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teams")
public class TeamController {
  private final TeamService teamService;

  public TeamController(TeamService teamService) {
    this.teamService = teamService;
  }

  @PostMapping("/register")
  public ResponseEntity<RegisterTeamResponse> register(@Valid @RequestBody RegisterTeamRequest req) {
    return ResponseEntity.ok(teamService.register(req));
  }
}