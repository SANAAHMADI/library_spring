
package com.sana.service.validator;

import com.sana.exception.LibraryExceptions.InvalidBookException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class BookValidator {

    public void validateRequiredField(String value, String fieldName) {

        if (value == null || value.isBlank()) {
            throw new InvalidBookException(
                    fieldName + " cannot be empty!"
            );
        }
    }

    public void validateLength(
            String value,
            int maxLength,
            String fieldName
    ) {

        if (value != null && value.trim().length() > maxLength) {
            throw new InvalidBookException(
                    fieldName + " cannot exceed " + maxLength + " characters!"
            );
        }
    }

    public int validateInteger(String input, String fieldName) {

        try {
            return Integer.parseInt(input.trim());

        } catch (NumberFormatException e) {
            throw new InvalidBookException(
                    fieldName + " must be a valid number!"
            );
        }
    }

    public void validatePublicationYear(int year) {

        int currentYear = LocalDate.now().getYear();

        if (year <= 0 || year > currentYear) {
            throw new InvalidBookException(
                    "Publication year must be between 1 and "
                            + currentYear + "!"
            );
        }
    }

    public void validateIsbn(String isbn) {

        if (isbn == null || isbn.isBlank()) {
            throw new InvalidBookException("ISBN cannot be empty!");
        }

        String normalizedIsbn = isbn.replaceAll("[-\\s]", "")
                .toUpperCase();

        if (!isValidIsbn(normalizedIsbn)) {
            throw new InvalidBookException("Invalid ISBN format!");
        }
    }

    private boolean isValidIsbn(String isbn) {

        return isbn != null && isbn.matches("\\d{10}");
    }
}
