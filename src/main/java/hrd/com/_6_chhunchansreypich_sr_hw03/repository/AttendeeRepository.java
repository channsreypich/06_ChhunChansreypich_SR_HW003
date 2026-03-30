package hrd.com._6_chhunchansreypich_sr_hw03.repository;


import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Attendee;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.AttendeeRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AttendeeRepository {
    @Results(id = "attendeeMapper", value ={
            @Result(property = "attendeeId", column = "attendee_id"),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email")
        }
    )

    @Select("""
        SELECT * FROM attendees
        ORDER BY attendee_id
        LIMIT #{size} OFFSET #{offset}
    """)
    List<Attendee> getAllAttendee(@Param("offset") Integer offset,
                                   @Param("size") Integer size);

    @ResultMap("attendeeMapper")
    @Select("""
        SELECT * FROM attendees WHERE attendee_id = #{attendeeId}
    """)
    Attendee getAttendeeById(@Param("attendeeId") Long attendeeId);


    @ResultMap("attendeeMapper")
    @Select("""
        INSERT INTO attendees (attendee_name, email)
        VALUES (#{req.attendeeName}, #{req.email})
        RETURNING *
    """)
    Attendee createAttendee(@Param("req") AttendeeRequest req);

    @ResultMap("attendeeMapper")
    @Select("""
        UPDATE attendees
        SET attendee_name = #{req.attendeeName},
            email = #{req.email}
        WHERE attendee_id = #{attendeeId}
        RETURNING *
    """)
    Attendee updateAttendeeById(Long attendeeId, AttendeeRequest req);

    @ResultMap("attendeeMapper")
    @Delete("""
        DELETE FROM attendees
        WHERE attendee_id = #{attendeeId}
    """)
    int deleteAttendeeById(Long attendeeId);

    @ResultMap("attendeeMapper")
    @Select("""
        SELECT a.attendee_id, a.attendee_name, a.email
        FROM attendees a
        INNER JOIN event_attendee ea ON a.attendee_id = ea.attendee_id
        WHERE ea.event_id = #{eventId}
    """)
    List<Attendee> getAttendeesByEventId(@Param("eventId") Long eventId);
}
