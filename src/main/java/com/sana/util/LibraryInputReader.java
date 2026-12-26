package com.sana.util;

import com.sana.exception.GlobalExceptionHandler;
import com.sana.exception.LibraryExceptions.LibraryException;
import com.sana.service.BookService;
import com.sana.service.validator.BookValidator;
import com.sana.service.validator.MemberValidator;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class LibraryInputReader {

    private final Scanner scanner;
    private final GlobalExceptionHandler exceptionHandler;
    private final BookService bookService;
    private final BookValidator bookValidator;
    private final MemberValidator memberValidator;

    public LibraryInputReader(
            Scanner scanner,
            GlobalExceptionHandler exceptionHandler,
            BookService bookService,
            BookValidator bookValidator,
            MemberValidator memberValidator
    ) {

        this.scanner = scanner;
        this.exceptionHandler = exceptionHandler;
        this.bookService = bookService;
        this.bookValidator = bookValidator;
        this.memberValidator = memberValidator;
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
                bookValidator.validateRequiredField(input, fieldName);
                bookValidator.validateLength(input, maxLength, fieldName);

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
                bookValidator.validateIsbn(isbn);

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
                int year = bookValidator.validateInteger(
                        input,
                        "Publication year"
                );

                bookValidator.validatePublicationYear(year);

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
                int age = Integer.parseInt(input.trim());

                memberValidator.validateAge(age);

                return age;

            } catch (NumberFormatException | LibraryException e) {
                exceptionHandler.handleException(e);
            }
        }
    }

    public Long readId(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                long id = Long.parseLong(input.trim());

                if (id <= 0) {
                    throw new IllegalArgumentException(
                            "ID must be greater than zero."
                    );
                }

                return id;

            } catch (IllegalArgumentException e) {
                exceptionHandler.handleException(e);
            }
        }
    }
}