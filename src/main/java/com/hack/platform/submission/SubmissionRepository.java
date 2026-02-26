package com.hack.platform.submission;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
  Optional<Submission> findBySubmissionId(String submissionId);
  Optional<Submission> findByEventIdAndTeamId(String eventId, String teamId);
  List<Submission> findByEventId(String eventId);
}