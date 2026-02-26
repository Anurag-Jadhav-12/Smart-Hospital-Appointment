package com.hack.platform.register.dto;

import java.time.LocalDateTime;

public class EventTeamRegistrationResponse {
  private String registrationId;
  private String eventId;
  private String teamId;
  private LocalDateTime registeredAt;

  public EventTeamRegistrationResponse(String registrationId, String eventId, String teamId, LocalDateTime registeredAt) {
    this.registrationId = registrationId;
    this.eventId = eventId;
    this.teamId = teamId;
    this.registeredAt = registeredAt;
  }

  public String getRegistrationId() { return registrationId; }
  public String getEventId() { return eventId; }
  public String getTeamId() { return teamId; }
  public LocalDateTime getRegisteredAt() { return registeredAt; }
}