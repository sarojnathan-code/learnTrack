package com.airtribe.learntrack.enums;

import com.airtribe.learntrack.exception.InvalidInputException;

public enum EnrollmentStatus {
	
	ACTIVE,
	COMPLETED,
	CANCELLED;
	
	public static EnrollmentStatus fromString(String value) throws InvalidInputException {
        for (EnrollmentStatus status : EnrollmentStatus.values()) {
            if (status.name().equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new InvalidInputException("Unknown status: " + value);
    }

}
