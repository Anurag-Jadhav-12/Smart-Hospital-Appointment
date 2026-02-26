package com.hack.platform.team.dto;

public class RegisterTeamResponse {
  private String teamId;

  public RegisterTeamResponse() {}
  public RegisterTeamResponse(String teamId) { this.teamId = teamId; }

  public String getTeamId() { return teamId; }
  public void setTeamId(String teamId) { this.teamId = teamId; }
}