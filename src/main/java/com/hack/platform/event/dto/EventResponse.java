package com.hack.platform.event.dto;

import com.hack.platform.event.EventStatus;
import java.time.LocalDateTime;

public class EventResponse {
  private String eventId;
  private String name;
  private String location;
  private LocalDateTime startAt;
  private LocalDateTime endAt;
  private EventStatus status;

  public EventResponse(String eventId, String name, String location,
                       LocalDateTime startAt, LocalDateTime endAt, EventStatus status) {
    this.eventId = eventId;
    this.name = name;
    this.location = location;
    this.startAt = startAt;
    this.endAt = endAt;
    this.status = status;
  }

  public String getEventId() { return eventId; }
  public String getName() { return name; }
  public String getLocation() { return location; }
  public LocalDateTime getStartAt() { return startAt; }
  public LocalDateTime getEndAt() { return endAt; }
  public EventStatus getStatus() { return status; }
}