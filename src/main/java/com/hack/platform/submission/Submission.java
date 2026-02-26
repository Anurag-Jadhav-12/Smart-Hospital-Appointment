package com.hack.platform.submission;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "submissions",
    uniqueConstraints = @UniqueConstraint(name = "uq_event_team_submission", columnNames = {"event_id", "team_id"}))
public class Submission {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "submission_id", nullable = false, unique = true, length = 32)
  private String submissionId;

  @Column(name = "event_id", nullable = false, length = 32)
  private String eventId;

  @Column(name = "team_id", nullable = false, length = 32)
  private String teamId;

  @Column(nullable = false, length = 150)
  private String title;

  @Column(columnDefinition = "TEXT")
  private String description;

  @Column(name = "github_url", length = 255)
  private String githubUrl;

  @Column(name = "ppt_url", length = 255)
  private String pptUrl;

  @Column(name = "video_url", length = 255)
  private String videoUrl;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private SubmissionStatus status;

  @Column(name = "submitted_at", nullable = false)
  private LocalDateTime submittedAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;

  @PrePersist
  void onCreate() {
    submittedAt = LocalDateTime.now();
    updatedAt = submittedAt;
  }

  @PreUpdate
  void onUpdate() {
    updatedAt = LocalDateTime.now();
  }

  // getters/setters
  public Long getId() { return id; }
  public String getSubmissionId() { return submissionId; }
  public void setSubmissionId(String submissionId) { this.submissionId = submissionId; }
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
  public SubmissionStatus getStatus() { return status; }
  public void setStatus(SubmissionStatus status) { this.status = status; }
  public LocalDateTime getSubmittedAt() { return submittedAt; }
  public LocalDateTime getUpdatedAt() { return updatedAt; }
}