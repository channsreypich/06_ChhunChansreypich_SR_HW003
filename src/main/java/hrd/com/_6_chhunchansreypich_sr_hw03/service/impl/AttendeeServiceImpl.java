package hrd.com._6_chhunchansreypich_sr_hw03.service.impl;

import hrd.com._6_chhunchansreypich_sr_hw03.exception.NotFoundException;
import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Attendee;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.AttendeeRequest;
import hrd.com._6_chhunchansreypich_sr_hw03.repository.AttendeeRepository;
import hrd.com._6_chhunchansreypich_sr_hw03.service.AttendeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {

    private  final AttendeeRepository attendeeRepository;
    @Override
    public List<Attendee> getAllAttendee(Integer page, Integer size) {

        Integer offset = (page - 1) * size;
        return attendeeRepository.getAllAttendee(offset, size);
    }

    @Override
    public Attendee getAttendeeById(Long attendeeId) {
        Attendee attendee = attendeeRepository.getAttendeeById(attendeeId);

        if (attendee == null) {
            throw new NotFoundException("Attendee with id " + attendeeId + " not found");
        }

        return attendee;
    }

    @Override
    public Attendee createAttendee(AttendeeRequest req) {
        return attendeeRepository.createAttendee(req);
    }

    @Override
    public Attendee updateAttendeeById(Long attendeeId, AttendeeRequest req) {
        Attendee attendee = attendeeRepository.updateAttendeeById(attendeeId, req);

        if (attendee == null) {
            throw new NotFoundException("Attendee with id " + attendeeId + " not found");
        }

        return attendee;
    }

    @Override
    public int deleteAttendeeById(Long attendeeId) {
        int deleted = attendeeRepository.deleteAttendeeById(attendeeId);

        if (deleted == 0) {
            throw new NotFoundException("Attendee with id " + attendeeId + " not found");
        }

        return deleted;
    }
}
