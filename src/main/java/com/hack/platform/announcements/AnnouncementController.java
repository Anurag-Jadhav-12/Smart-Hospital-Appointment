package com.hack.platform.announcements;

import com.hack.platform.announcements.dto.AnnouncementRequest;
import com.hack.platform.announcements.dto.AnnouncementResponse;
import com.hack.platform.web.AnnouncementForm;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@RestController
@RequestMapping("/api/announcements")
public class AnnouncementController {
  private final AnnouncementService announcementService;

  public AnnouncementController(AnnouncementService announcementService) {
    this.announcementService = announcementService;
  }

  @PostMapping("/send")
  public ResponseEntity<AnnouncementResponse> send(@Valid @RequestBody AnnouncementRequest req) {
    return ResponseEntity.ok(announcementService.sendAnnouncement(req));
  }
  
  @GetMapping("/admin/announcements")
  public String announcementsPage(Model model) {
    model.addAttribute("announcementForm", new AnnouncementForm());
    return "announcements";
  }

  @PostMapping("/admin/announcements")
  public String sendAnnouncement(
      @Valid @ModelAttribute("announcementForm") AnnouncementForm form,
      BindingResult bindingResult,
      RedirectAttributes redirectAttributes
  ) {
    if (bindingResult.hasErrors()) {
      return "announcements"; // re-render same page with errors
    }

    // call your mail service here
    // mailService.send(form.getTo(), form.getSubject(), form.getMessage());

    redirectAttributes.addFlashAttribute("success", "Announcement sent");
    return "redirect:/admin/announcements";
  }
}