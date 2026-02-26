// src/main/java/com/hack/platform/announcement/AnnouncementPageController.java
package com.hack.platform.announcements;

import com.hack.platform.announcements.dto.SendAnnouncementRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/announcements")
public class AnnouncementPageController {

  private final AnnouncementMailService mailService;

  public AnnouncementPageController(AnnouncementMailService mailService) {
    this.mailService = mailService;
  }

  @GetMapping
  public String page(Model model) {
    model.addAttribute("form", new SendAnnouncementRequest());
    return "announcements";
  }

  @PostMapping
  public String send(@Valid @ModelAttribute("form") SendAnnouncementRequest form, BindingResult br, Model model) {
    if (br.hasErrors()) return "announcements";

    int sent = mailService.sendAnnouncement(form);
    model.addAttribute("success", "Announcement sent to " + sent + " recipients");
    model.addAttribute("form", new SendAnnouncementRequest());
    return "announcements";
  }
}