package com.airtribe.learntrack.exception;

public class EntityNotFoundException extends Exception{
	
	public EntityNotFoundException() {
        super();
    }

    // Constructor that accepts a custom message
    public EntityNotFoundException(String message) {
        super(message);
    }

    // Constructor that accepts a message and the original cause
    public EntityNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

}
