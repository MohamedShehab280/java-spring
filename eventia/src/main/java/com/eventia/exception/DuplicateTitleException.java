package com.eventia.exception;

public class DuplicateTitleException extends RuntimeException {

    public DuplicateTitleException(String title) {
        super("an event with the title '" + title + "' already exists");
    }
}
