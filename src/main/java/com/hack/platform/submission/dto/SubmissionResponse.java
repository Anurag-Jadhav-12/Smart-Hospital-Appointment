package com.hack.platform.submission.dto;

import com.hack.platform.submission.SubmissionStatus;
import java.time.LocalDateTime;

public class SubmissionResponse {
  private String submissionId;
  private String eventId;
  private String teamId;
  private String title;
  private String description;
  private String githubUrl;
  private String pptUrl;
  private String videoUrl;
  private SubmissionStatus status;
  private LocalDateTime submittedAt;

  public SubmissionResponse(
      String submissionId, String eventId, String teamId,
      String title, String description, String githubUrl,
      String pptUrl, String videoUrl, SubmissionStatus status,
      LocalDateTime submittedAt
  ) {
    this.submissionId = submissionId;
    this.eventId = eventId;
    this.teamId = teamId;
    this.title = title;
    this.description = description;
    this.githubUrl = githubUrl;
    this.pptUrl = pptUrl;
    this.videoUrl = videoUrl;
    this.status = status;
    this.submittedAt = submittedAt;
  }

  public String getSubmissionId() { return submissionId; }
  public String getEventId() { return eventId; }
  public String getTeamId() { return teamId; }
  public String getTitle() { return title; }
  public String getDescription() { return description; }
  public String getGithubUrl() { return githubUrl; }
  public String getPptUrl() { return pptUrl; }
  public String getVideoUrl() { return videoUrl; }
  public SubmissionStatus getStatus() { return status; }
  public LocalDateTime getSubmittedAt() { return submittedAt; }
}