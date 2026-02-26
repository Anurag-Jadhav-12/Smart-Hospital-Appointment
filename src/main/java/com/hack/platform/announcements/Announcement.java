// src/main/java/com/hack/platform/announcement/Announcement.java
package com.hack.platform.announcements;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "announcements")
public class Announcement {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 200)
  private String subject;

  @Column(nullable = false, columnDefinition = "TEXT")
  private String message;

  @Column(nullable = false, length = 30)
  private String audience;

  @Column(nullable = false)
  private int recipientCount;

  @Column(nullable = false)
  private Instant createdAt;

  @PrePersist
  void onCreate() {
    this.createdAt = Instant.now();
  }

  public Long getId() { return id; }

  public String getSubject() { return subject; }
  public void setSubject(String subject) { this.subject = subject; }

  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }

  public String getAudience() { return audience; }
  public void setAudience(String audience) { this.audience = audience; }

  public int getRecipientCount() { return recipientCount; }
  public void setRecipientCount(int recipientCount) { this.recipientCount = recipientCount; }

  public Instant getCreatedAt() { return createdAt; }
}