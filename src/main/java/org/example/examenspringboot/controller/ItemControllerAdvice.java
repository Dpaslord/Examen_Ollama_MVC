package org.example.examenspringboot.controller;

import org.example.examenspringboot.dto.ErrorResponseDTO;
import org.example.examenspringboot.exception.ItemAlreadyExistsException;
import org.example.examenspringboot.exception.ItemNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Global exception handler for the application.
 * This class handles exceptions thrown by controllers and provides a centralized way to manage error responses.
 */
@ControllerAdvice
class ItemControllerAdvice {

    /**
     * Handles the {@link ItemNotFoundException}.
     * This method is triggered when an {@link ItemNotFoundException} is thrown.
     * It returns a 404 Not Found response with a JSON body containing the error details.
     *
     * @param e The {@link ItemNotFoundException} that was thrown.
     * @return A {@link ResponseEntity} containing the error response.
     */
    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleItemNotFoundException(ItemNotFoundException e) {
        ErrorResponseDTO responseDTO = new ErrorResponseDTO(e.getMessage(), "NOT_FOUND", 404);

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .body(responseDTO);
    }

    /**
     * Handles the {@link ItemAlreadyExistsException}.
     * This method is triggered when an {@link ItemAlreadyExistsException} is thrown.
     * It returns a 409 Conflict response with a JSON body containing the error details.
     *
     * @param e The {@link ItemAlreadyExistsException} that was thrown.
     * @return A {@link ResponseEntity} containing the error response.
     */
    @ExceptionHandler(ItemAlreadyExistsException.class)
    public ResponseEntity<ErrorResponseDTO> handleItemAlreadyExistsException(ItemAlreadyExistsException e) {
        ErrorResponseDTO responseDTO = new ErrorResponseDTO(e.getMessage(), "CONFLICT", 409);

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                .body(responseDTO);
    }
}
