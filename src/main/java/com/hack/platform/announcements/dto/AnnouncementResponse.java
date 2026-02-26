package com.hack.platform.announcements.dto;

public class AnnouncementResponse {
  private Long announcementId;
  private int sent;
  private int failed;

  public AnnouncementResponse() {}

  public AnnouncementResponse(Long announcementId, int sent, int failed) {
    this.announcementId = announcementId;
    this.sent = sent;
    this.failed = failed;
  }

  public Long getAnnouncementId() { return announcementId; }
  public void setAnnouncementId(Long announcementId) { this.announcementId = announcementId; }

  public int getSent() { return sent; }
  public void setSent(int sent) { this.sent = sent; }

  public int getFailed() { return failed; }
  public void setFailed(int failed) { this.failed = failed; }
}