package hrd.com._6_chhunchansreypich_sr_hw03.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendeeResponse {
    private Long attendeeId;
    private String attendeeName;
    private String email;
}