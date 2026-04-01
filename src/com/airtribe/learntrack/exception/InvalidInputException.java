package com.airtribe.learntrack.exception;

public class InvalidInputException extends Exception{

	public InvalidInputException() {
        super();
    }

    // Constructor that accepts a custom message
    public InvalidInputException(String message) {
        super(message);
    }

    // Constructor that accepts a message and the original cause
    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }

}
