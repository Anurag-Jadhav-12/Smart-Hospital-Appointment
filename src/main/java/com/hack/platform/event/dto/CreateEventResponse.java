package com.hack.platform.event.dto;

public class CreateEventResponse {
  private String eventId;

  public CreateEventResponse(String eventId) {
    this.eventId = eventId;
  }

  public String getEventId() { return eventId; }
}