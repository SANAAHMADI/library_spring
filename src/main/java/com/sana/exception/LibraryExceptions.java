package com.sana.exception;

public class LibraryExceptions {

    public static class LibraryException extends RuntimeException {
        public LibraryException(String message) {
            super(message);
        }
    }

    public static class InvalidBookException extends LibraryException {
        public InvalidBookException(String message) {
            super(message);
        }
    }

    public static class DuplicateIsbnException extends LibraryException {
        public DuplicateIsbnException(String isbn) {
            super("A book with ISBN " + isbn + " already exists.");
        }
    }

    public static class BookNotFoundException extends LibraryException {
        public BookNotFoundException(String message) {
            super(message);
        }
    }

    public static class InvalidMemberException extends LibraryException {
        public InvalidMemberException(String message) {
            super(message);
        }
    }

    public static class MemberNotFoundException extends LibraryException {
        public MemberNotFoundException(String message) {
            super(message);
        }
    }

    public static class InvalidBorrowException extends LibraryException {
        public InvalidBorrowException(String message) {
            super(message);
        }
    }

    public static class BorrowNotFoundException extends LibraryException {
        public BorrowNotFoundException(String message) {
            super(message);
        }
    }
}