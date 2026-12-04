package com.eventia.exception;

public class EventNotFoundException extends RuntimeException {

    public EventNotFoundException(Long id) {
        super("no event with id " + id);
    }
}
