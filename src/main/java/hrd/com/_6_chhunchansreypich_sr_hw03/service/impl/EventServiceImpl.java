package hrd.com._6_chhunchansreypich_sr_hw03.service.impl;

import hrd.com._6_chhunchansreypich_sr_hw03.exception.NotFoundException;
import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Attendee;
import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Event;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.EventRequest;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.EventResponse;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.VenueResponse;
import hrd.com._6_chhunchansreypich_sr_hw03.repository.AttendeeRepository;
import hrd.com._6_chhunchansreypich_sr_hw03.repository.EventRepository;
import hrd.com._6_chhunchansreypich_sr_hw03.service.EventService;
import hrd.com._6_chhunchansreypich_sr_hw03.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final VenueService venueService;
    private final AttendeeRepository attendeeRepository;

    @Override
    public List<Event> getAllEvent(Integer page, Integer size) {
        Integer offset = (page - 1) * size;
        return eventRepository.getAllEvent(offset, size);
    }

    @Override
    public Event getEventById(Long eventId) {
        Event event = eventRepository.getEventById(eventId);

        if (event == null) {
            throw new NotFoundException("Event with id " + eventId + " not found");
        }

        return event;
    }

    @Override
    public EventResponse createEvent(EventRequest req) {

        VenueResponse venue = venueService.getVenueById(req.getVenueId());

        for (Long attendeeId : req.getAttendeeId()) {
            Attendee attendee = attendeeRepository.getAttendeeById(attendeeId);
            if (attendee == null) {
                throw new NotFoundException("Attendee with id " + attendeeId + " not found");
            }
        }

        Event event = eventRepository.createEvent(req);

        for (Long attendeeId : req.getAttendeeId()) {
            eventRepository.insertEventAttendee(event.getEventId(), attendeeId);
        }

        List<Attendee> attendees = attendeeRepository.getAttendeesByEventId(event.getEventId());

        return new EventResponse(
                event.getEventId(),
                event.getEventName(),
                event.getEventDate(),
                venue,
                attendees
        );
    }

    @Override
    public EventResponse updateEventById(Long eventId, EventRequest req) {

        Event existingEvent = eventRepository.getEventById(eventId);
        if (existingEvent == null) {
            throw new NotFoundException("Event with id " + eventId + " not found");
        }

        VenueResponse venue = venueService.getVenueById(req.getVenueId());

        for (Long attendeeId : req.getAttendeeId()) {
            Attendee attendee = attendeeRepository.getAttendeeById(attendeeId);
            if (attendee == null) {
                throw new NotFoundException("Attendee with id " + attendeeId + " not found");
            }
        }

        Event event = eventRepository.updateEventById(eventId, req);

        eventRepository.deleteEventAttendeesByEventId(eventId);

        for (Long attendeeId : req.getAttendeeId()) {
            eventRepository.insertEventAttendee(eventId, attendeeId);
        }

        List<Attendee> attendees = attendeeRepository.getAttendeesByEventId(eventId);

        return new EventResponse(
                event.getEventId(),
                event.getEventName(),
                event.getEventDate(),
                venue,
                attendees
        );
    }

    @Override
    public int deleteEventById(Long eventId) {
        eventRepository.deleteEventAttendeesByEventId(eventId);

        int deleted = eventRepository.deleteEventById(eventId);

        if (deleted == 0) {
            throw new NotFoundException("Event with id " + eventId + " not found");
        }

        return deleted;
    }
}