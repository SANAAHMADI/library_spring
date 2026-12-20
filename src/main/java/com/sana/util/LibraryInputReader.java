package com.sana.util;

import com.sana.exception.LibraryExceptionHandler;
import com.sana.exception.LibraryExceptionHandler.LibraryException;
import com.sana.service.BookService;

import java.util.Scanner;

public class LibraryInputReader {

    private final Scanner scanner;
    private final LibraryExceptionHandler exceptionHandler;
    private final BookService bookService;

    public LibraryInputReader(
            Scanner scanner,
            LibraryExceptionHandler exceptionHandler,
            BookService bookService
    ) {
        this.scanner = scanner;
        this.exceptionHandler = exceptionHandler;
        this.bookService = bookService;
    }

    public String readRequiredString(
            String prompt,
            String fieldName,
            int maxLength
    ) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                exceptionHandler.validateRequiredField(input, fieldName);
                exceptionHandler.validateLength(input, maxLength, fieldName);

                return input.trim();

            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public String readIsbn(boolean checkRegistration) {

        while (true) {

            System.out.print("Enter ISBN: ");
            String isbn = scanner.nextLine().trim();

            try {
                exceptionHandler.validateIsbn(isbn);

                if (checkRegistration) {
                    bookService.validateIsbnForRegistration(isbn);
                }

                return isbn;

            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public int readPublicationYear() {

        while (true) {

            System.out.print("Enter publication year: ");
            String input = scanner.nextLine();

            try {
                int year = exceptionHandler.validateInteger(
                        input,
                        "Publication year"
                );

                exceptionHandler.validatePublicationYear(year);

                return year;

            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public int readMemberAge() {

        while (true) {

            System.out.print("Enter age: ");
            String input = scanner.nextLine();

            try {
                int age = Integer.parseInt(input);

                if (age < 18) {
                    throw new LibraryException("Age cannot be less than 18.");
                }

                return age;

            } catch (NumberFormatException e) {
                System.out.println("Error: Age must be a valid number.");

            } catch (LibraryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}