package hrd.com._6_chhunchansreypich_sr_hw03.model.response;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Attendee;
import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Venue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EventResponse {
    private Long eventId;
    private String eventName;
    private Instant eventDate;
    private VenueResponse venue;
    private List<Attendee> attendees;
}
