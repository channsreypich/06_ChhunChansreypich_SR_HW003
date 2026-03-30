package hrd.com._6_chhunchansreypich_sr_hw03.service;

import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Venue;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.VenueRequest;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.VenueResponse;

import java.util.List;

public interface VenueService {
    List<Venue> getAllVenues(Integer page, Integer size);

    VenueResponse getVenueById(Long venueId);

    Venue createVenue(VenueRequest req);

    Venue updateVenueById(Long venueId, VenueRequest req);

    int deleteVenueById(Long venueId);
}
