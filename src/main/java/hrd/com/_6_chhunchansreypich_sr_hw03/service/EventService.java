package hrd.com._6_chhunchansreypich_sr_hw03.service;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Event;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.EventRequest;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.EventResponse;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface EventService {
    List<Event> getAllEvent(Integer page, Integer size);

    Event getEventById(Long eventId);

    EventResponse createEvent(EventRequest req);

    EventResponse updateEventById(Long eventId, EventRequest req);

    int deleteEventById(Long eventId);
}
