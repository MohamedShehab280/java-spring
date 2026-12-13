package com.eventia.service;

import com.eventia.exception.DuplicateTitleException;
import com.eventia.exception.EventNotFoundException;
import com.eventia.exception.VenueNotFoundException;
import com.eventia.model.Event;
import com.eventia.model.Venue;
import com.eventia.repository.EventRepository;
import com.eventia.repository.VenueRepository;
import com.eventia.web.dto.CreateEventRequest;
import com.eventia.web.dto.EventDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final EventRepository repository;
    private final VenueRepository venueRepository;

    public EventService(EventRepository repository, VenueRepository venueRepository) {
        this.repository = repository;
        this.venueRepository = venueRepository;
    }

    public List<EventDto> findAll() {
        List<EventDto> result = new ArrayList<>();
        for (Event event : repository.findAll()) {
            result.add(toDto(event));
        }
        return result;
    }

    public EventDto findById(Long id) {
        return toDto(getEvent(id));
    }

    public EventDto create(CreateEventRequest request) {
        if (repository.existsByTitleIgnoreCase(request.title())) {
            throw new DuplicateTitleException(request.title());
        }
        Venue venue = getVenue(request.venueId());
        Event event = new Event(request.title(), request.capacity(), request.startsAt(), venue);
        return toDto(repository.save(event));
    }

    public EventDto update(Long id, CreateEventRequest request) {
        Event event = getEvent(id);
        if (!event.getTitle().equalsIgnoreCase(request.title()) && repository.existsByTitleIgnoreCase(request.title())) {
            throw new DuplicateTitleException(request.title());
        }
        event.setTitle(request.title());
        event.setCapacity(request.capacity());
        event.setStartsAt(request.startsAt());
        event.setVenue(getVenue(request.venueId()));
        return toDto(repository.save(event));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new EventNotFoundException(id);
        }
        repository.deleteById(id);
    }

    private Event getEvent(Long id) {
        Optional<Event> event = repository.findById(id);
        if (event.isEmpty()) {
            throw new EventNotFoundException(id);
        }
        return event.get();
    }

    private Venue getVenue(Long id) {
        Optional<Venue> venue = venueRepository.findById(id);
        if (venue.isEmpty()) {
            throw new VenueNotFoundException(id);
        }
        return venue.get();
    }

    private EventDto toDto(Event event) {
        return new EventDto(event.getId(), event.getTitle(), event.getCapacity(), event.getStartsAt(),
                event.getVenue().getName());
    }
}
