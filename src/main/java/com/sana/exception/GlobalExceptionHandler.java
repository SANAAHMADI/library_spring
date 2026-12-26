
package com.sana.exception;

import com.sana.exception.LibraryExceptions.LibraryException;
import org.springframework.stereotype.Component;

@Component
public class GlobalExceptionHandler {

    public void handleException(Exception exception) {

        switch (exception) {
            case LibraryException libraryException -> {

                System.out.println("\n[LIBRARY ERROR]");
                System.out.println(libraryException.getMessage());
            }
            case NumberFormatException numberFormatException -> {
                System.out.println("\n[INPUT ERROR]");
                System.out.println(numberFormatException.getMessage());
            }
            case IllegalArgumentException illegalArgumentException -> {
                System.out.println("\n[INVALID ARGUMENT]");
                System.out.println(illegalArgumentException.getMessage());
            }
            default -> handleUnexpectedException(exception);
        }
    }

    public void handleUnexpectedException(Exception exception) {

        System.out.println("\n[SYSTEM ERROR]");
        System.out.println("Something went wrong. Please try again.");

        exception.printStackTrace();
    }
}
