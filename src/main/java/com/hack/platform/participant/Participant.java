package com.hack.platform.participant;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "participants")
public class Participant {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "participant_id", nullable = false, unique = true, length = 30)
  private String participantId;

  @Column(nullable = false, length = 120)
  private String name;

  @Column(nullable = false, unique = true, length = 180)
  private String email;

  @Column(length = 30)
  private String phone;

  @Column(length = 180)
  private String college;

  @Column(name = "created_at", insertable = false, updatable = false)
  private LocalDateTime createdAt;

  public Long getId() { return id; }

  public String getParticipantId() { return participantId; }
  public void setParticipantId(String participantId) { this.participantId = participantId; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }

  public String getCollege() { return college; }
  public void setCollege(String college) { this.college = college; }

  public LocalDateTime getCreatedAt() { return createdAt; }
}