
package com.sana.service.impl;

import com.sana.dto.book.BookCreateRequestDto;
import com.sana.dto.book.BookResponseDto;
import com.sana.dto.book.BookUpdateRequestDto;
import com.sana.exception.LibraryExceptions.BookNotFoundException;
import com.sana.exception.LibraryExceptions.DuplicateIsbnException;
import com.sana.exception.LibraryExceptions.InvalidBookException;
import com.sana.model.Book;
import com.sana.repository.BookRepository;
import com.sana.service.BookService;
import com.sana.service.validator.BookValidator;
import com.sana.util.LibraryIdGenerator;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final LibraryIdGenerator idGenerator;
    private final BookValidator bookValidator;

    public BookServiceImpl(
            BookRepository bookRepository,
            @Qualifier("bookIdGenerator") LibraryIdGenerator idGenerator,
            BookValidator bookValidator
    ) {

        this.bookRepository = bookRepository;
        this.idGenerator = idGenerator;
        this.bookValidator = bookValidator;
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

        return toResponseDto(book);
    }

    private void validateBookCreate(BookCreateRequestDto request) {

        if (request == null) {
            throw new InvalidBookException(
                    "Book request cannot be null."
            );
        }

        validateBookFields(
                request.getTitle(),
                request.getAuthor(),
                request.getIsbn(),
                request.getPublicationYear()
        );
    }

    private void validateBookUpdate(BookUpdateRequestDto request) {

        if (request == null) {
            throw new InvalidBookException(
                    "Book request cannot be null."
            );
        }

        validateBookFields(
                request.getTitle(),
                request.getAuthor(),
                request.getIsbn(),
                request.getPublicationYear()
        );
    }

    private void validateBookFields(
            String title,
            String author,
            String isbn,
            int publicationYear
    ) {

        bookValidator.validateRequiredField(title, "Title");
        bookValidator.validateLength(title, 150, "Title");

        bookValidator.validateRequiredField(author, "Author");
        bookValidator.validateLength(author, 100, "Author");

        bookValidator.validateIsbn(isbn);
        bookValidator.validatePublicationYear(publicationYear);
    }

    @Override
    public List<BookResponseDto> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public void validateIsbnForRegistration(String isbn) {

        bookValidator.validateIsbn(isbn);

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

        return toResponseDto(book);
    }

    @Override
    public BookResponseDto updateBook(BookUpdateRequestDto request) {

        validateBookUpdate(request);

        Book book = bookRepository.findById(request.getId())
                .orElseThrow(() ->
                        new BookNotFoundException(
                                "Book not found with ID: " + request.getId()
                        )
                );

        String stringIsbn = request.getIsbn();

        boolean duplicateIsbn = bookRepository.findByIsbn(stringIsbn)
                .filter(existingBook ->
                        !existingBook.getId().equals(book.getId())
                )
                .isPresent();

        if (duplicateIsbn) {
            throw new DuplicateIsbnException(stringIsbn);
        }

        book.setTitle(request.getTitle().trim());
        book.setAuthor(request.getAuthor().trim());
        book.setIsbn(stringIsbn);
        book.setPublicationYear(request.getPublicationYear());

        bookRepository.update(book);

        return toResponseDto(book);
    }

    @Override
    public void deleteBook(Long id) {

        if (!bookRepository.deleteById(id)) {
            throw new BookNotFoundException(
                    "Book not found with ID: " + id
            );
        }
    }

    private BookResponseDto toResponseDto(Book book) {

        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getPublicationYear()
        );
    }
}
