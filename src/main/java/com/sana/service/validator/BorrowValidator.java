
package com.sana.service.validator;

import org.springframework.stereotype.Component;
import com.sana.exception.LibraryExceptions.InvalidBorrowException;

import java.time.LocalDate;

@Component
public class BorrowValidator {

    public void validateBorrowDate(LocalDate borrowDate) {

        if (borrowDate == null) {
            throw new InvalidBorrowException("Borrow date cannot be null!");
        }

        if (borrowDate.isAfter(LocalDate.now())) {
            throw new InvalidBorrowException("Borrow date cannot be in the future!");
        }
    }

    public void validateReturnDate(LocalDate borrowDate, LocalDate returnDate) {

        if (returnDate == null) {
            throw new InvalidBorrowException("Return date cannot be null!");
        }

        if (borrowDate == null) {
            throw new InvalidBorrowException("Borrow date cannot be null!");
        }

        if (returnDate.isBefore(borrowDate)) {
            throw new InvalidBorrowException("Return date cannot be before borrow date!");
        }
    }

    public void validateBorrowDuration(
            LocalDate borrowDate,
            LocalDate returnDate,
            int maxDays) {

        validateReturnDate(borrowDate, returnDate);

        long duration = java.time.temporal.ChronoUnit.DAYS
                .between(borrowDate, returnDate);

        if (duration > maxDays) {
            throw new InvalidBorrowException(
                    "Borrow duration cannot exceed " + maxDays + " days!"
            );
        }
    }
}
