package hrd.com._6_chhunchansreypich_sr_hw03.controller;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Venue;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.VenueRequest;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.ApiResponse;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.VenueResponse;
import hrd.com._6_chhunchansreypich_sr_hw03.service.VenueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/venues")
@RequiredArgsConstructor
public class VenueController {

    private final VenueService venueService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Venue>>> getAllVenues(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size
    ) {
        List<Venue> venues = venueService.getAllVenues(page, size);

        return ResponseEntity.ok(
                ApiResponse.<List<Venue>>builder()
                        .success(true)
                        .status(200)
                        .message("Get all venue successfully")
                        .payload(venues)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @GetMapping("/{venue-id}")
    public ResponseEntity<ApiResponse<VenueResponse>> getVenueById(
            @PathVariable("venue-id") Long venueId
    ) {
        VenueResponse venue = venueService.getVenueById(venueId);

        return ResponseEntity.ok(
                ApiResponse.<VenueResponse>builder()
                        .success(true)
                        .status(200)
                        .message("Get venue by id successfully")
                        .payload(venue)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Venue>> createVenue(@Valid @RequestBody VenueRequest req) {
        Venue venue = venueService.createVenue(req);

        return ResponseEntity.ok(
                ApiResponse.<Venue>builder()
                        .success(true)
                        .status(201)
                        .message("Venue created successfully")
                        .payload(venue)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @PutMapping("/{venue-id}")
    public ResponseEntity<ApiResponse<Venue>> updateVenueById(
            @PathVariable("venue-id") Long venueId,
            @Valid @RequestBody VenueRequest req
    ) {
        Venue venue = venueService.updateVenueById(venueId, req);

        return ResponseEntity.ok(
                ApiResponse.<Venue>builder()
                        .success(true)
                        .status(200)
                        .message("Venue updated successfully")
                        .payload(venue)
                        .timestamps(Instant.now())
                        .build()
        );
    }

    @DeleteMapping("/{venue-id}")
    public ResponseEntity<ApiResponse<Void>> deleteVenueById(
            @PathVariable("venue-id") Long venueId
    ) {
        venueService.deleteVenueById(venueId);

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .success(true)
                        .status(200)
                        .message("Venue deleted successfully")
                        .timestamps(Instant.now())
                        .build()
        );
    }
}