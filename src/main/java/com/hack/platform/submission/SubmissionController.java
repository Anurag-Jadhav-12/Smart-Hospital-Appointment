package com.hack.platform.submission;

import com.hack.platform.submission.dto.CreateSubmissionRequest;
import com.hack.platform.submission.dto.CreateSubmissionResponse;
import com.hack.platform.submission.dto.SubmissionResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

  private final SubmissionService submissionService;

  public SubmissionController(SubmissionService submissionService) {
    this.submissionService = submissionService;
  }

  @PostMapping
  public ResponseEntity<CreateSubmissionResponse> create(@Valid @RequestBody CreateSubmissionRequest req) {
    return ResponseEntity.ok(submissionService.create(req));
  }

  @GetMapping("/{submissionId}")
  public ResponseEntity<SubmissionResponse> get(@PathVariable String submissionId) {
    return ResponseEntity.ok(submissionService.get(submissionId));
  }

  @GetMapping
  public ResponseEntity<List<SubmissionResponse>> listByEvent(@RequestParam String eventId) {
    return ResponseEntity.ok(submissionService.listByEvent(eventId));
  }
}