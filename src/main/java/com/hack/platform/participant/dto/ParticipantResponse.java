package com.hack.platform.participant.dto;

public class ParticipantResponse {
  private String participantId;
  private String name;
  private String email;
  private String phone;
  private String college;

  public ParticipantResponse(String participantId, String name, String email, String phone, String college) {
    this.participantId = participantId;
    this.name = name;
    this.email = email;
    this.phone = phone;
    this.college = college;
  }

  public String getParticipantId() { return participantId; }
  public String getName() { return name; }
  public String getEmail() { return email; }
  public String getPhone() { return phone; }
  public String getCollege() { return college; }
}