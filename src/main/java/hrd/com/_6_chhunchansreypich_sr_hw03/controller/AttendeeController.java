package hrd.com._6_chhunchansreypich_sr_hw03.controller;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Attendee;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.AttendeeRequest;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.ApiResponse;
import hrd.com._6_chhunchansreypich_sr_hw03.service.AttendeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendees")
@RequiredArgsConstructor
public class AttendeeController {

    private final AttendeeService attendeeService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Attendee>>> getAllAttendee(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        List<Attendee> attendee = attendeeService.getAllAttendee(page, size);

        return ResponseEntity.ok(
                ApiResponse.<List<Attendee>>builder()
                        .success(true)
                        .status(200)
                        .message("Fetched Attendee successfully")
                        .payload(attendee)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @GetMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> getAttendeeById(@PathVariable Long attendeeId) {

        Attendee attendee = attendeeService.getAttendeeById(attendeeId);
        return ResponseEntity.ok(
                ApiResponse.<Attendee>builder()
                        .success(true)
                        .status(200)
                        .message("Fetch attendee by Id successfully")
                        .payload(attendee)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Attendee>> createAttendee(@Valid @RequestBody AttendeeRequest req) {
        System.out.println(req);

        Attendee attendee = attendeeService.createAttendee(req);

        return ResponseEntity.status(201).body(
                ApiResponse.<Attendee>builder()
                        .success(true)
                        .status(201)
                        .message("Attendee created successfully")
                        .payload(attendee)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @PutMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Attendee>> updateAttendeeById(
            @PathVariable Long attendeeId,
            @Valid @RequestBody AttendeeRequest req) {

        Attendee attendee = attendeeService.updateAttendeeById(attendeeId, req);

        return ResponseEntity.ok(
                ApiResponse.<Attendee>builder()
                        .success(true)
                        .status(200)
                        .message("Attendee updated successfully")
                        .payload(attendee)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @DeleteMapping("/{attendeeId}")
    public ResponseEntity<ApiResponse<Void>> deleteAttendeeById(@PathVariable Long attendeeId) {
        attendeeService.deleteAttendeeById(attendeeId);
        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .status(200)
                        .message("Attendee deleted successfully")
                        .timestamps(Instant.now())
                        .build()
        );
    }
}