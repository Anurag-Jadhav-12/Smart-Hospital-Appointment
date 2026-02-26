package com.hack.platform.submission.dto;

public class CreateSubmissionResponse {
  private String submissionId;

  public CreateSubmissionResponse(String submissionId) {
    this.submissionId = submissionId;
  }

  public String getSubmissionId() { return submissionId; }
}