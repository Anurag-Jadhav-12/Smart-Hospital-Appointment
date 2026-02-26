// src/main/java/com/hack/platform/announcement/dto/SendAnnouncementRequest.java
package com.hack.platform.announcements.dto;

import jakarta.validation.constraints.NotBlank;

public class SendAnnouncementRequest {

  @NotBlank
  private String subject;

  @NotBlank
  private String message;

  @NotBlank
  private String audience; // ALL_PARTICIPANTS | ALL_TEAMS | ALL

  private String customEmails; // comma-separated optional

  public String getSubject() { return subject; }
  public void setSubject(String subject) { this.subject = subject; }

  public String getMessage() { return message; }
  public void setMessage(String message) { this.message = message; }

  public String getAudience() { return audience; }
  public void setAudience(String audience) { this.audience = audience; }

  public String getCustomEmails() { return customEmails; }
  public void setCustomEmails(String customEmails) { this.customEmails = customEmails; }
}