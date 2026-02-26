package com.hack.platform.event;

import com.hack.platform.event.dto.CreateEventRequest;
import com.hack.platform.event.dto.CreateEventResponse;
import com.hack.platform.event.dto.EventResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

  private final EventService eventService;

  public EventController(EventService eventService) {
    this.eventService = eventService;
  }

  @PostMapping
  public ResponseEntity<CreateEventResponse> create(@Valid @RequestBody CreateEventRequest req) {
    return ResponseEntity.ok(eventService.create(req));
  }

  @GetMapping("/{eventId}")
  public ResponseEntity<EventResponse> get(@PathVariable String eventId) {
    return ResponseEntity.ok(eventService.get(eventId));
  }

  @GetMapping
  public ResponseEntity<List<EventResponse>> list() {
    return ResponseEntity.ok(eventService.list());
  }
}