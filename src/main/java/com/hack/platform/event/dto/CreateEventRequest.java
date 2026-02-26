package com.hack.platform.event.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

public class CreateEventRequest {

  @NotBlank
  private String name;

  private String location;
  private LocalDateTime startAt;
  private LocalDateTime endAt;

  // getters/setters
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getLocation() { return location; }
  public void setLocation(String location) { this.location = location; }
  public LocalDateTime getStartAt() { return startAt; }
  public void setStartAt(LocalDateTime startAt) { this.startAt = startAt; }
  public LocalDateTime getEndAt() { return endAt; }
  public void setEndAt(LocalDateTime endAt) { this.endAt = endAt; }
}