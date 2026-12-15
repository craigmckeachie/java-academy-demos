package com.pluralsight.sakilaapi.exception;

// our own exception: thrown when an actor breaks one of the app's rules
public class InvalidActorException extends RuntimeException {

    public InvalidActorException(String message) {
        super(message);
    }
}
