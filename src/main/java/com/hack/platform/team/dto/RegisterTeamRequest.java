package com.hack.platform.team.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class RegisterTeamRequest {
  @NotBlank
  private String teamName;

  @NotNull @Valid
  private MemberDto leader;

  @Valid
  private List<MemberDto> members;

  public String getTeamName() { return teamName; }
  public void setTeamName(String teamName) { this.teamName = teamName; }

  public MemberDto getLeader() { return leader; }
  public void setLeader(MemberDto leader) { this.leader = leader; }

  public List<MemberDto> getMembers() { return members; }
  public void setMembers(List<MemberDto> members) { this.members = members; }
}