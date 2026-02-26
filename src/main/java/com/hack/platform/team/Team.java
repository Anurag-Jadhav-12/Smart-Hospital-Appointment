package com.hack.platform.team;

import jakarta.persistence.*;

@Entity
@Table(name = "teams")
public class Team {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "team_id", nullable = false, unique = true)
  private String teamId;

  @Column(name = "team_name", nullable = false)
  private String teamName;

  @Column(name = "leader_name", nullable = false)
  private String leaderName;

  @Column(name = "leader_email", nullable = false)
  private String leaderEmail;

  @Column(name = "leader_phone")
  private String leaderPhone;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getTeamId() { return teamId; }
  public void setTeamId(String teamId) { this.teamId = teamId; }

  public String getTeamName() { return teamName; }
  public void setTeamName(String teamName) { this.teamName = teamName; }

  public String getLeaderName() { return leaderName; }
  public void setLeaderName(String leaderName) { this.leaderName = leaderName; }

  public String getLeaderEmail() { return leaderEmail; }
  public void setLeaderEmail(String leaderEmail) { this.leaderEmail = leaderEmail; }

  public String getLeaderPhone() { return leaderPhone; }
  public void setLeaderPhone(String leaderPhone) { this.leaderPhone = leaderPhone; }
}