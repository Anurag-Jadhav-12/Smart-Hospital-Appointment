package com.hack.platform.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AnnouncementForm {
  @NotBlank
  private String subject;

  @NotBlank
  private String message;

  // optional if you support single recipient
  @Email
  private String to;

protected String getSubject() {
	return subject;
}

protected void setSubject(String subject) {
	this.subject = subject;
}

protected String getMessage() {
	return message;
}

protected void setMessage(String message) {
	this.message = message;
}

protected String getTo() {
	return to;
}

protected void setTo(String to) {
	this.to = to;
}

  
  // getters/setters
}