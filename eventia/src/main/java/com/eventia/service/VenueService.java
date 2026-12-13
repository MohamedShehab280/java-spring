package com.eventia.service;

import com.eventia.model.Venue;
import com.eventia.repository.VenueRepository;
import com.eventia.web.dto.CreateVenueRequest;
import com.eventia.web.dto.VenueDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VenueService {

    private final VenueRepository repository;

    public VenueService(VenueRepository repository) {
        this.repository = repository;
    }

    public List<VenueDto> findAll() {
        List<VenueDto> result = new ArrayList<>();
        for (Venue venue : repository.findAll()) {
            result.add(toDto(venue));
        }
        return result;
    }

    public VenueDto create(CreateVenueRequest request) {
        Venue venue = new Venue(request.name(), request.city());
        return toDto(repository.save(venue));
    }

    private VenueDto toDto(Venue venue) {
        return new VenueDto(venue.getId(), venue.getName(), venue.getCity());
    }
}
