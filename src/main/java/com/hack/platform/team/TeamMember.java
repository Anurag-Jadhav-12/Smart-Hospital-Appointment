package com.hack.platform.team;

import jakarta.persistence.*;

@Entity
@Table(name = "team_members")
public class TeamMember {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "team_id_fk")
  private Team team;

  @Column(nullable = false)
  private String name;

  @Column(nullable = false)
  private String email;

  private String phone;

  @Column(name = "is_leader")
  private boolean isLeader;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Team getTeam() { return team; }
  public void setTeam(Team team) { this.team = team; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }

  public boolean isLeader() { return isLeader; }
  public void setLeader(boolean leader) { isLeader = leader; }
}