package com.hack.platform.submission.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateSubmissionRequest {

  @NotBlank
  private String eventId;

  @NotBlank
  private String teamId;

  @NotBlank
  private String title;

  private String description;
  private String githubUrl;
  private String pptUrl;
  private String videoUrl;

  public String getEventId() { return eventId; }
  public void setEventId(String eventId) { this.eventId = eventId; }
  public String getTeamId() { return teamId; }
  public void setTeamId(String teamId) { this.teamId = teamId; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public String getGithubUrl() { return githubUrl; }
  public void setGithubUrl(String githubUrl) { this.githubUrl = githubUrl; }
  public String getPptUrl() { return pptUrl; }
  public void setPptUrl(String pptUrl) { this.pptUrl = pptUrl; }
  public String getVideoUrl() { return videoUrl; }
  public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
}