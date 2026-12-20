
package com.sana.service.impl;

import com.sana.dto.book.BookCreateRequestDto;
import com.sana.service.BookService;
import com.sana.dto.book.BookResponseDto;
import com.sana.dto.book.BookUpdateRequestDto;
import com.sana.exception.LibraryExceptionHandler;
import com.sana.exception.LibraryExceptionHandler.BookNotFoundException;
import com.sana.exception.LibraryExceptionHandler.DuplicateIsbnException;
import com.sana.exception.LibraryExceptionHandler.InvalidBookException;
import com.sana.model.Book;
import com.sana.repository.BookRepository;
import com.sana.util.LibraryIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final LibraryIdGenerator idGenerator;

    private final LibraryExceptionHandler exceptionHandler;

    public BookServiceImpl(
            BookRepository bookRepository,
            @Qualifier("bookIdGenerator") LibraryIdGenerator idGenerator,
            LibraryExceptionHandler exceptionHandler) {

        this.bookRepository = bookRepository;
        this.idGenerator = idGenerator;
        this.exceptionHandler = exceptionHandler;
    }

    @Override
    public void validateBook(Long bookId) {

        if (!bookRepository.exists(bookId)) {
            throw new BookNotFoundException(
                    "Book not found with ID: " + bookId
            );
        }
    }

    @Override
    public BookResponseDto registerBook(BookCreateRequestDto request) {

        validateBookCreate(request);

        String stringIsbn = request.getIsbn();

        if (bookRepository.findByIsbn(stringIsbn).isPresent()) {
            throw new DuplicateIsbnException(stringIsbn);
        }

        Long id = idGenerator.nextId();

        Book book = new Book(
                id,
                request.getTitle().trim(),
                request.getAuthor().trim(),
                stringIsbn,
                request.getPublicationYear()
        );

        bookRepository.save(book);

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear()
        );
    }

    private void validateBookCreate(BookCreateRequestDto request) {

        if (request == null) {
            throw new InvalidBookException("Book request cannot be null.");
        }

        exceptionHandler.validateRequiredField(request.getTitle(), "Title");
        exceptionHandler.validateLength(request.getTitle(), 150, "Title");

        exceptionHandler.validateRequiredField(request.getAuthor(), "Author");
        exceptionHandler.validateLength(request.getAuthor(), 100, "Author");

        exceptionHandler.validateIsbn(request.getIsbn());

        exceptionHandler.validatePublicationYear(request.getPublicationYear());
    }


    private boolean isValidIsbn(String isbn) {
        return isbn != null && isbn.matches("\\d{10}");
    }

    @Override
    public List<BookResponseDto> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(book -> new BookResponseDto(
                        book.getId(),
                        book.getTitle(),
                        book.getAuthor(),
                        book.getIsbn(),
                        book.getPublicationYear()
                ))
                .toList();
    }

    @Override
    public void validateIsbnForRegistration(String isbn) {

        if (!isValidIsbn(isbn)) {
            throw new InvalidBookException("Invalid ISBN format.");
        }

        if (bookRepository.findByIsbn(isbn).isPresent()) {
            throw new DuplicateIsbnException(isbn);
        }
    }

    @Override
    public BookResponseDto getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with ID: " + id
                        )
                );

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear()
        );
    }

    private void validateBookUpdate(BookUpdateRequestDto request) {

        if (request == null) {
            throw new InvalidBookException("Book request cannot be null.");
        }

        exceptionHandler.validateRequiredField(request.getTitle(), "Book title");
        exceptionHandler.validateLength(request.getTitle(), 150, "Book title");

        exceptionHandler.validateRequiredField(request.getAuthor(), "Author");
        exceptionHandler.validateLength(request.getAuthor(), 100, "Author");

        exceptionHandler.validateIsbn(request.getIsbn());

        exceptionHandler.validatePublicationYear(request.getPublicationYear());
    }

    @Override
    public BookResponseDto updateBook(BookUpdateRequestDto request) {

        if (request == null) {
            throw new InvalidBookException("Book request cannot be null.");
        }

        Book book = bookRepository.findById(request.getId())
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with ID: " + request.getId()
                        )
                );

        validateBookUpdate(request);

        String stringIsbn = request.getIsbn();

        boolean duplicateIsbn = bookRepository.findByIsbn(stringIsbn)
                .filter(existingBook -> !existingBook.getId().equals(book.getId()))
                .isPresent();

        if (duplicateIsbn) {
            throw new DuplicateIsbnException(stringIsbn);
        }

        book.setTitle(request.getTitle().trim());
        book.setAuthor(request.getAuthor().trim());
        book.setIsbn(stringIsbn);
        book.setPublicationYear(request.getPublicationYear());

        bookRepository.update(book);

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear()
        );
    }

    @Override
    public void deleteBook(Long id) {

        if (!bookRepository.deleteById(id)) {
            throw new BookNotFoundException(
                    "Book not found with ID: " + id
            );
        }
    }
}
