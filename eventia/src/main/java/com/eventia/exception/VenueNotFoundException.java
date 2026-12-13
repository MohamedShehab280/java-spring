package com.eventia.exception;

public class VenueNotFoundException extends RuntimeException {

    public VenueNotFoundException(Long id) {
        super("no venue with id " + id);
    }
}
