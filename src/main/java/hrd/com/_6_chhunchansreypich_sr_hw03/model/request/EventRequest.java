package hrd.com._6_chhunchansreypich_sr_hw03.model.request;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Venue;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {

    @NotNull
    @NotBlank(message = "Event name is required")
    private String eventName;

    @NotNull(message = "Event date is required")
    @FutureOrPresent(message = "Event date must be present or future")
    private Instant eventDate;

    @NotNull(message = "Venue id is required")
    @Positive(message = "Venue id must be positive")
    private Long venueId;

    @NotEmpty(message = "Attendee id list is required")
    private List<@NotNull(message = "Attendee id cannot be null")
    @Positive(message = "Attendee id must be positive") Long> attendeeId;
}
