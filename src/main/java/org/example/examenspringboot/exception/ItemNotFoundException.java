package org.example.examenspringboot.exception;

/**
 * Exception thrown when an item cannot be found in the database.
 * This extends {@link RuntimeException} for unchecked exception handling.
 */
public class ItemNotFoundException extends RuntimeException {

    /**
     * Constructs a new ItemNotFoundException with the specified detail message.
     *
     * @param message the detail message describing the reason for the exception.
     */
    public ItemNotFoundException(String message) {
        super(message);
    }
}
