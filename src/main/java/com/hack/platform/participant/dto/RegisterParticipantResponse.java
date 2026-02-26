package com.hack.platform.participant.dto;

public class RegisterParticipantResponse {
  private String participantId;

  public RegisterParticipantResponse(String participantId) {
    this.participantId = participantId;
  }

  public String getParticipantId() { return participantId; }
}