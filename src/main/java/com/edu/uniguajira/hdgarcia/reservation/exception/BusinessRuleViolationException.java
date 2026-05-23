package com.edu.uniguajira.hdgarcia.reservation.exception;

/**
 * Thrown when a reservation operation violates a business rule.
 */
public class BusinessRuleViolationException extends RuntimeException {

	/**
	 * Creates an exception with the given detail message.
	 *
	 * @param message human-readable description of the violated rule
	 */
	public BusinessRuleViolationException(String message) {
		super(message);
	}
}
