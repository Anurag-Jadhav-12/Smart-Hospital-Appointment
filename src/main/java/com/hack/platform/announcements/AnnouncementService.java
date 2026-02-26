package com.hack.platform.announcements;

import com.hack.platform.announcements.dto.AnnouncementRequest;
import com.hack.platform.announcements.dto.AnnouncementResponse;
import com.hack.platform.team.Team;
import com.hack.platform.team.TeamRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AnnouncementService {
  private final AnnouncementRepository announcementRepository;
  private final AnnouncementRecipientRepository recipientRepository;
  private final TeamRepository teamRepository;
  private final JavaMailSender mailSender;

  private final String mailFrom;

  public AnnouncementService(
    AnnouncementRepository announcementRepository,
    AnnouncementRecipientRepository recipientRepository,
    TeamRepository teamRepository,
    JavaMailSender mailSender,
    @Value("${app.mail.from}") String mailFrom
  ) {
    this.announcementRepository = announcementRepository;
    this.recipientRepository = recipientRepository;
    this.teamRepository = teamRepository;
    this.mailSender = mailSender;
    this.mailFrom = mailFrom;
  }

  private List<String> resolveRecipients(String sendToRaw) {
    String sendTo = sendToRaw.trim();

    if (sendTo.equalsIgnoreCase("all")) {
      List<Team> teams = teamRepository.findAll();
      List<String> emails = new ArrayList<>();
      for (Team t : teams) {
        if (t.getLeaderEmail() != null && !t.getLeaderEmail().isBlank()) {
          emails.add(t.getLeaderEmail().trim().toLowerCase(Locale.ROOT));
        }
      }
      return emails;
    }

    return teamRepository.findByTeamId(sendTo)
      .map(t -> List.of(t.getLeaderEmail().trim().toLowerCase(Locale.ROOT)))
      .orElseThrow(() -> new RuntimeException("Team not found: " + sendTo));
  }

  private void sendEmail(String to, String subject, String content) {
    SimpleMailMessage msg = new SimpleMailMessage();
    msg.setFrom(mailFrom);
    msg.setTo(to);
    msg.setSubject(subject);
    msg.setText(content);
    mailSender.send(msg);
  }

  @Transactional
  public AnnouncementResponse sendAnnouncement(AnnouncementRequest req) {
    List<String> recipients = resolveRecipients(req.getSendTo());

    Announcement ann = new Announcement();
    ann.setSubject(req.getSubject().trim());
    ann.setMessage(req.getContent()); // entity field name is message
    ann.setAudience(req.getSendTo().trim().toLowerCase(Locale.ROOT)); // ✅ entity field is audience
    ann.setRecipientCount(recipients.size()); // ✅ store count
    announcementRepository.save(ann);

    int sent = 0;
    int failed = 0;

    for (String email : recipients) {
      AnnouncementRecipient r = new AnnouncementRecipient();
      r.setAnnouncement(ann);
      r.setEmail(email);

      try {
        sendEmail(email, ann.getSubject(), ann.getMessage());
        r.setStatus("SENT");
        r.setError(null);
        sent++;
      } catch (Exception e) {
        r.setStatus("FAILED");
        r.setError(e.getMessage());
        failed++;
      }

      recipientRepository.save(r);
    }

    return new AnnouncementResponse(ann.getId(), sent, failed);
  }
}