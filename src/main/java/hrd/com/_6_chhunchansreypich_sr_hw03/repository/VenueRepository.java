package hrd.com._6_chhunchansreypich_sr_hw03.repository;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Venue;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.VenueRequest;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface VenueRepository {

    @Results(id = "venueMapper", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name"),
            @Result(property = "location", column = "location")
    })
    @Select("""
        SELECT * FROM venues
        LIMIT #{size} OFFSET #{offset}
    """)
    List<Venue> getAllVenues(
            @Param("offset") Integer offset,
            @Param("size") Integer size
    );

    @ResultMap("venueMapper")
    @Select("""
        SELECT * FROM venues WHERE venue_id = #{venueId};
    """)
    Venue getVenueById(Long venueId);


    @ResultMap("venueMapper")
    @Select("""
        INSERT INTO venues VALUES (default, #{req.venueName}, #{req.location}) RETURNING *
    """)
    Venue createVenue(@Param("req") VenueRequest req);

    @ResultMap("venueMapper")
    @Select("""
        UPDATE venues SET venue_name = #{req.venueName}, location = #{req.location} WHERE venue_id = #{venueId} RETURNING *;
    """)
    Venue updateVenueById(Long venueId,@Param("req") VenueRequest req);


    @ResultMap("venueMapper")
    @Delete(
        "DELETE FROM venues WHERE venue_id = #{venueId}"
    )
    int deleteVenueById(@Param("venueId") Long venueId);
}
