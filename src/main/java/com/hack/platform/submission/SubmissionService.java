package com.hack.platform.submission;

import com.hack.platform.common.IdGeneratorService;
import com.hack.platform.event.EventRepository;
import com.hack.platform.register.EventTeamRegistrationRepository;
import com.hack.platform.submission.dto.CreateSubmissionRequest;
import com.hack.platform.submission.dto.CreateSubmissionResponse;
import com.hack.platform.submission.dto.SubmissionResponse;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SubmissionService {

  private final SubmissionRepository submissionRepository;
  private final EventRepository eventRepository;
  private final EventTeamRegistrationRepository registrationRepository;
  private final IdGeneratorService idGeneratorService;

  public SubmissionService(
      SubmissionRepository submissionRepository,
      EventRepository eventRepository,
      EventTeamRegistrationRepository registrationRepository,
      IdGeneratorService idGeneratorService
  ) {
    this.submissionRepository = submissionRepository;
    this.eventRepository = eventRepository;
    this.registrationRepository = registrationRepository;
    this.idGeneratorService = idGeneratorService;
  }

  private String nextSubmissionId() {
    return idGeneratorService.next("SUBMISSION", "SUB", 6);
  }

  @Transactional
  public CreateSubmissionResponse create(CreateSubmissionRequest req) {
    String eventId = req.getEventId().trim();
    String teamId = req.getTeamId().trim();

    eventRepository.findByEventId(eventId)
        .orElseThrow(() -> new IllegalArgumentException("Event not found: " + eventId));

    registrationRepository.findByEventIdAndTeamId(eventId, teamId)
        .orElseThrow(() -> new IllegalArgumentException("Team is not registered for this event"));

    submissionRepository.findByEventIdAndTeamId(eventId, teamId).ifPresent(s -> {
      throw new IllegalArgumentException("Submission already exists for this team in this event");
    });

    Submission s = new Submission();
    s.setSubmissionId(nextSubmissionId());
    s.setEventId(eventId);
    s.setTeamId(teamId);
    s.setTitle(req.getTitle().trim());
    s.setDescription(req.getDescription());
    s.setGithubUrl(req.getGithubUrl());
    s.setPptUrl(req.getPptUrl());
    s.setVideoUrl(req.getVideoUrl());
    s.setStatus(SubmissionStatus.SUBMITTED);

    submissionRepository.save(s);
    return new CreateSubmissionResponse(s.getSubmissionId());
  }

  public SubmissionResponse get(String submissionId) {
    Submission s = submissionRepository.findBySubmissionId(submissionId)
        .orElseThrow(() -> new IllegalArgumentException("Submission not found: " + submissionId));
    return toResponse(s);
  }

  public List<SubmissionResponse> listByEvent(String eventId) {
    return submissionRepository.findByEventId(eventId)
        .stream()
        .map(this::toResponse)
        .toList();
  }

  private SubmissionResponse toResponse(Submission s) {
    return new SubmissionResponse(
        s.getSubmissionId(),
        s.getEventId(),
        s.getTeamId(),
        s.getTitle(),
        s.getDescription(),
        s.getGithubUrl(),
        s.getPptUrl(),
        s.getVideoUrl(),
        s.getStatus(),
        s.getSubmittedAt()
    );
  }
}