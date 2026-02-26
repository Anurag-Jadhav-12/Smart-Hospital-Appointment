package com.hack.platform.register;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "event_team_registrations",
    uniqueConstraints = @UniqueConstraint(name = "uq_event_team", columnNames = {"event_id", "team_id"}))
public class EventTeamRegistration {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "registration_id", nullable = false, unique = true, length = 32)
  private String registrationId;

  @Column(name = "event_id", nullable = false, length = 32)
  private String eventId;

  @Column(name = "team_id", nullable = false, length = 32)
  private String teamId;

  @Column(name = "registered_at", nullable = false)
  private LocalDateTime registeredAt;

  @PrePersist
  void onCreate() {
    registeredAt = LocalDateTime.now();
  }

  // getters/setters
  public Long getId() { return id; }
  public String getRegistrationId() { return registrationId; }
  public void setRegistrationId(String registrationId) { this.registrationId = registrationId; }
  public String getEventId() { return eventId; }
  public void setEventId(String eventId) { this.eventId = eventId; }
  public String getTeamId() { return teamId; }
  public void setTeamId(String teamId) { this.teamId = teamId; }
  public LocalDateTime getRegisteredAt() { return registeredAt; }
}