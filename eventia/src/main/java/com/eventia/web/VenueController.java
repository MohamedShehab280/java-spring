package com.eventia.web;

import com.eventia.service.VenueService;
import com.eventia.web.dto.CreateVenueRequest;
import com.eventia.web.dto.VenueDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    private final VenueService service;

    public VenueController(VenueService service) {
        this.service = service;
    }

    @GetMapping
    public List<VenueDto> findAll() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<VenueDto> create(@Valid @RequestBody CreateVenueRequest request) {
        VenueDto created = service.create(request);
        return ResponseEntity
                .created(URI.create("/api/venues/" + created.id()))
                .body(created);
    }
}
