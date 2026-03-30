package hrd.com._6_chhunchansreypich_sr_hw03.service;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Attendee;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.AttendeeRequest;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface AttendeeService {
    List<Attendee> getAllAttendee(Integer page, Integer size);

    Attendee getAttendeeById(Long attendeeId);

    Attendee createAttendee(AttendeeRequest req);

    Attendee updateAttendeeById(Long attendeeId, AttendeeRequest req);

    int deleteAttendeeById(Long attendeeId);
}
