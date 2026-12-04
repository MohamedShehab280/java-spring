package com.eventia.service;

import com.eventia.exception.DuplicateTitleException;
import com.eventia.exception.EventNotFoundException;
import com.eventia.repository.InMemoryEventRepository;
import com.eventia.web.dto.CreateEventRequest;
import com.eventia.web.dto.EventDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    private final InMemoryEventRepository repository;

    public EventService(InMemoryEventRepository repository) {
        this.repository = repository;
    }

    public List<EventDto> findAll() {
        return repository.findAll();
    }

    public EventDto findById(Long id) {
        Optional<EventDto> event = repository.findById(id);
        if (event.isEmpty()) {
            throw new EventNotFoundException(id);
        }
        return event.get();
    }

    public EventDto create(CreateEventRequest request) {
        if (repository.existsByTitle(request.title())) {
            throw new DuplicateTitleException(request.title());
        }
        return repository.save(request.title(), request.capacity(), request.startsAt());
    }

    public EventDto update(Long id, CreateEventRequest request) {
        EventDto current = findById(id);
        if (!current.title().equalsIgnoreCase(request.title()) && repository.existsByTitle(request.title())) {
            throw new DuplicateTitleException(request.title());
        }
        return repository.update(id, request.title(), request.capacity(), request.startsAt());
    }

    public void delete(Long id) {
        boolean deleted = repository.deleteById(id);
        if (!deleted) {
            throw new EventNotFoundException(id);
        }
    }
}
