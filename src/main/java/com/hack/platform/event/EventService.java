package com.hack.platform.event;

import com.hack.platform.common.IdGeneratorService;
import com.hack.platform.event.dto.CreateEventRequest;
import com.hack.platform.event.dto.CreateEventResponse;
import com.hack.platform.event.dto.EventResponse;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventService {

  private final EventRepository eventRepository;
  private final IdGeneratorService idGeneratorService;

  public EventService(EventRepository eventRepository, IdGeneratorService idGeneratorService) {
    this.eventRepository = eventRepository;
    this.idGeneratorService = idGeneratorService;
  }

  private String nextEventId() {
    return idGeneratorService.next("EVENT", "EVT", 6);
  }

  @Transactional
  public CreateEventResponse create(CreateEventRequest req) {
    Event e = new Event();
    e.setEventId(nextEventId());
    e.setName(req.getName().trim());
    e.setLocation(req.getLocation() == null ? null : req.getLocation().trim());
    e.setStartAt(req.getStartAt());
    e.setEndAt(req.getEndAt());
    e.setStatus(EventStatus.ACTIVE);

    eventRepository.save(e);
    return new CreateEventResponse(e.getEventId());
  }

  public EventResponse get(String eventId) {
    Event e = eventRepository.findByEventId(eventId)
        .orElseThrow(() -> new IllegalArgumentException("Event not found: " + eventId));
    return toResponse(e);
  }

  public List<EventResponse> list() {
    return eventRepository.findAll().stream().map(this::toResponse).toList();
  }

  private EventResponse toResponse(Event e) {
    return new EventResponse(
        e.getEventId(),
        e.getName(),
        e.getLocation(),
        e.getStartAt(),
        e.getEndAt(),
        e.getStatus()
    );
  }
}