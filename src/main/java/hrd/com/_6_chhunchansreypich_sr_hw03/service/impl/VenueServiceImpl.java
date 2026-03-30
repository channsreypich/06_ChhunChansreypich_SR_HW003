package hrd.com._6_chhunchansreypich_sr_hw03.service.impl;

import hrd.com._6_chhunchansreypich_sr_hw03.exception.NotFoundException;
import hrd.com._6_chhunchansreypich_sr_hw03.model.entity.Venue;
import hrd.com._6_chhunchansreypich_sr_hw03.model.request.VenueRequest;
import hrd.com._6_chhunchansreypich_sr_hw03.model.response.VenueResponse;
import hrd.com._6_chhunchansreypich_sr_hw03.repository.VenueRepository;
import hrd.com._6_chhunchansreypich_sr_hw03.service.VenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;
//    private final ModelMapper modelMapper;

    @Override
    public List<Venue> getAllVenues(Integer page, Integer size) {
        Integer offset = (page - 1) * size;
        return venueRepository.getAllVenues(offset, size);
    }

    @Override
    public VenueResponse getVenueById(Long venueId) {
        Venue venue = venueRepository.getVenueById(venueId);

        if (venue == null) {
            throw new NotFoundException("Venue with id " + venueId + " not found");
        }

//        return modelMapper.map(venue, VenueResponse.class);
        return new VenueResponse(
                venue.getVenueId(),
                venue.getVenueName(),
                venue.getLocation()
        );
    }

    @Override
    public Venue createVenue(VenueRequest req) {
        return venueRepository.createVenue(req);
    }

    @Override
    public Venue updateVenueById(Long venueId, VenueRequest req) {
        Venue updatedVenue = venueRepository.updateVenueById(venueId, req);

        if (updatedVenue == null) {
            throw new NotFoundException("Venue with id " + venueId + " not found");
        }

        return updatedVenue;
    }

    @Override
    public int deleteVenueById(Long venueId) {
        int deleted = venueRepository.deleteVenueById(venueId);

        if (deleted == 0) {
            throw new NotFoundException("Venue with id " + venueId + " not found");
        }

        return deleted;
    }
}