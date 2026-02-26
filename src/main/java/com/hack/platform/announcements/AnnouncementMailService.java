// src/main/java/com/hack/platform/announcement/AnnouncementMailService.java
package com.hack.platform.announcements;

import com.hack.platform.announcements.dto.SendAnnouncementRequest;
import com.hack.platform.participant.Participant;
import com.hack.platform.participant.ParticipantRepository;
import com.hack.platform.team.TeamMember;
import com.hack.platform.team.TeamMemberRepository;
import jakarta.mail.internet.MimeMessage;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AnnouncementMailService {

  private final JavaMailSender mailSender;
  private final ParticipantRepository participantRepository;
  private final TeamMemberRepository teamMemberRepository;
  private final AnnouncementRepository announcementRepository;

  @Value("${app.mail.from:no-reply@hackathon.local}")
  private String from;

  public AnnouncementMailService(
      JavaMailSender mailSender,
      ParticipantRepository participantRepository,
      TeamMemberRepository teamMemberRepository,
      AnnouncementRepository announcementRepository
  ) {
    this.mailSender = mailSender;
    this.participantRepository = participantRepository;
    this.teamMemberRepository = teamMemberRepository;
    this.announcementRepository = announcementRepository;
  }

  @Transactional
  public int sendAnnouncement(SendAnnouncementRequest req) {
    Set<String> recipients = new LinkedHashSet<>();

    String audience = req.getAudience().trim().toUpperCase();

    if ("ALL_PARTICIPANTS".equals(audience) || "ALL".equals(audience)) {
      List<Participant> participants = participantRepository.findAll();
      for (Participant p : participants) {
        if (p.getEmail() != null && !p.getEmail().isBlank()) {
          recipients.add(p.getEmail().trim().toLowerCase());
        }
      }
    }

    if ("ALL_TEAMS".equals(audience) || "ALL".equals(audience)) {
      List<TeamMember> teamMembers = teamMemberRepository.findAll();
      for (TeamMember m : teamMembers) {
        if (m.getEmail() != null && !m.getEmail().isBlank()) {
          recipients.add(m.getEmail().trim().toLowerCase());
        }
      }
    }

    // custom emails (optional)
    if (req.getCustomEmails() != null && !req.getCustomEmails().isBlank()) {
      String[] parts = req.getCustomEmails().split(",");
      for (String e : parts) {
        String email = e.trim().toLowerCase();
        if (!email.isBlank()) recipients.add(email);
      }
    }

    if (recipients.isEmpty()) {
      throw new RuntimeException("No recipients found for selected audience");
    }

    // Send (simple loop; good enough for tonight)
    for (String to : recipients) {
      sendOne(to, req.getSubject().trim(), req.getMessage().trim());
    }

    Announcement a = new Announcement();
    a.setSubject(req.getSubject().trim());
    a.setMessage(req.getMessage().trim());
    a.setAudience(audience);
    a.setRecipientCount(recipients.size());
    announcementRepository.save(a);

    return recipients.size();
  }

  private void sendOne(String to, String subject, String message) {
    try {
      MimeMessage mimeMessage = mailSender.createMimeMessage();
      MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, "UTF-8");
      helper.setFrom(from);
      helper.setTo(to);
      helper.setSubject(subject);

      // plain text (safe/simple)
      helper.setText(message, false);

      mailSender.send(mimeMessage);
    } catch (Exception e) {
      throw new RuntimeException("Failed to send email to: " + to + " reason: " + e.getMessage(), e);
    }
  }
}