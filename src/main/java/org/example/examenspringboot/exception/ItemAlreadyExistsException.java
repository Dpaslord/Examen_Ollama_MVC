package org.example.examenspringboot.exception;

/**
 * Exception thrown when attempting to create a new item that already exists in the system.
 * This extends {@link RuntimeException} for unchecked exception handling.
 */
public class ItemAlreadyExistsException extends RuntimeException {

    /**
     * Constructs a new ItemAlreadyExistsException with the specified detail message.
     *
     * @param message the detail message describing the reason for the exception.
     */
    public ItemAlreadyExistsException(String message) {
        super(message);
    }
}
