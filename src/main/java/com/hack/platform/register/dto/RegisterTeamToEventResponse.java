package com.hack.platform.register.dto;

public class RegisterTeamToEventResponse {
  private String registrationId;

  public RegisterTeamToEventResponse(String registrationId) {
    this.registrationId = registrationId;
  }

  public String getRegistrationId() { return registrationId; }
}