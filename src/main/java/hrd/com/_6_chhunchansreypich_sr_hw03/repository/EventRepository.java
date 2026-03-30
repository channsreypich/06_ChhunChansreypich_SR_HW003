package hrd.com._6_chhunchansreypich_sr_hw03.repository;


import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Event;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.EventRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EventRepository {

    @Results(id = "eventMapper", value = {
            @Result(property = "eventId", column = "event_id"),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venueId", column = "venue_id")
    })
    @Select("""
        SELECT * FROM events
        ORDER BY event_id
        LIMIT #{size} OFFSET #{offset}
    """)
    List<Event> getAllEvent(@Param("offset") Integer offset, @Param("size") Integer size);

    @ResultMap("eventMapper")
    @Select("""
        SELECT * FROM events
        WHERE event_id = #{eventId}
    """)
    Event getEventById(@Param("eventId") Long eventId);

    @ResultMap("eventMapper")
    @Select("""
        INSERT INTO events (event_name, event_date, venue_id)
        VALUES (#{req.eventName}, #{req.eventDate}, #{req.venueId})
        RETURNING *
    """)
    Event createEvent(@Param("req") EventRequest req);

    @Select("""
        INSERT INTO event_attendee (event_id, attendee_id)
        VALUES (#{eventId}, #{attendeeId})
    """)
    void insertEventAttendee(@Param("eventId") Long eventId,
                             @Param("attendeeId") Long attendeeId);

    @ResultMap("eventMapper")
    @Select("""
        UPDATE events
        SET event_name = #{req.eventName},
            event_date = #{req.eventDate},
            venue_id = #{req.venueId}
        WHERE event_id = #{eventId}
        RETURNING *
    """)
    Event updateEventById(@Param("eventId") Long eventId,
                          @Param("req") EventRequest req);

    @Delete("""
        DELETE FROM event_attendee
        WHERE event_id = #{eventId}
    """)
    void deleteEventAttendeesByEventId(@Param("eventId") Long eventId);

    @Delete("""
        DELETE FROM events
        WHERE event_id = #{eventId}
    """)
    int deleteEventById(@Param("eventId") Long eventId);
}