package hrd.com._6_chhunchansreypich_sr_hw03.controller;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Event;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.EventRequest;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.ApiResponse;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.EventResponse;
import hrd.com._6_chhunchansreypich_sr_hw03.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Event>>> getAllEvent(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        List<Event> events = eventService.getAllEvent(page, size);

        return ResponseEntity.ok(
                ApiResponse.<List<Event>>builder()
                        .success(true)
                        .status(200)
                        .message("Fetched all events successfully")
                        .payload(events)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @GetMapping("/{event-id}")
    public ResponseEntity<ApiResponse<Event>> getEventById(
            @PathVariable("event-id") Long eventId) {

        Event event = eventService.getEventById(eventId);

        return ResponseEntity.ok(
                ApiResponse.<Event>builder()
                        .success(true)
                        .status(200)
                        .message("Get event by id successfully")
                        .payload(event)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EventResponse>> createEvent(@Valid @RequestBody EventRequest req) {
        EventResponse response = eventService.createEvent(req);

        return ResponseEntity.status(201).body(
                ApiResponse.<EventResponse>builder()
                        .success(true)
                        .status(201)
                        .message("Event created successfully")
                        .payload(response)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @PutMapping("/{event-id}")
    public ResponseEntity<ApiResponse<EventResponse>> updateEventById(
            @PathVariable("event-id") Long eventId,
            @Valid @RequestBody EventRequest req) {

        EventResponse event = eventService.updateEventById(eventId, req);

        return ResponseEntity.ok(
                ApiResponse.<EventResponse>builder()
                        .success(true)
                        .status(200)
                        .message("Updated event with id " + eventId + " successfully")
                        .payload(event)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @DeleteMapping("/{event-id}")
    public ResponseEntity<ApiResponse<Void>> deleteEventById(
            @PathVariable("event-id") Long eventId) {

        eventService.deleteEventById(eventId);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .status(200)
                        .message("Event deleted successfully")
                        .timestamps(Instant.now())
                        .build()
        );
    }
}
