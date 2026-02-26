package com.hack.platform.announcements;

import jakarta.persistence.*;

@Entity
@Table(name = "announcement_recipients")
public class AnnouncementRecipient {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false)
  @JoinColumn(name = "announcement_id")
  private Announcement announcement;

  @Column(nullable = false)
  private String email;

  @Column(nullable = false)
  private String status;

  @Column(columnDefinition = "TEXT")
  private String error;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public Announcement getAnnouncement() { return announcement; }
  public void setAnnouncement(Announcement announcement) { this.announcement = announcement; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }

  public String getError() { return error; }
  public void setError(String error) { this.error = error; }
}