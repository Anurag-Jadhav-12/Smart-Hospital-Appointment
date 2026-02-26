package com.hack.platform.announcements.dto;

import jakarta.validation.constraints.NotBlank;

public class AnnouncementRequest {
  @NotBlank
  private String subject;

  @NotBlank
  private String content;

  @NotBlank
  private String sendTo;

  public String getSubject() { return subject; }
  public void setSubject(String subject) { this.subject = subject; }

  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }

  public String getSendTo() { return sendTo; }
  public void setSendTo(String sendTo) { this.sendTo = sendTo; }
}