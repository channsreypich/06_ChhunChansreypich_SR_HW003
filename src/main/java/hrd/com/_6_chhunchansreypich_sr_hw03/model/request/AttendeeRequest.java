package hrd.com._6_chhunchansreypich_sr_hw03.model.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendeeRequest {

    @NotNull
    @NotBlank(message = "Attendee name is required")
    @Size(min = 2, max = 100, message = "Attendee name must be between 2 and 100 characters")
    private String attendeeName;

    @NotNull
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
}
