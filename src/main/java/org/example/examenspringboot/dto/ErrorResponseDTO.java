package org.example.examenspringboot.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

/**
 * Data Transfer Object representing an error response structure.
 * This class is typically used to format the body of an HTTP response when an error occurs.
 */
@Data
@AllArgsConstructor
@Getter
public class ErrorResponseDTO {

    /**
     * A descriptive message explaining the error.
     */
    private String message;

    /**
     * A short string indicating the type or category of the error.
     */
    private String error;

    /**
     * The specific numeric code associated with the error (e.g., HTTP status code).
     */
    private Integer errorCode;

    /**
     * Default no-args constructor.
     */
    public ErrorResponseDTO() {}
}
