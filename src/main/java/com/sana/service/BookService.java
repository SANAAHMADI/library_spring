
package com.sana.service;

import com.sana.dto.book.BookCreateRequestDto;
import com.sana.dto.book.BookResponseDto;
import com.sana.dto.book.BookUpdateRequestDto;

import java.util.List;

public interface BookService {

    void validateBook(Long bookId);

    BookResponseDto registerBook(BookCreateRequestDto request);

    List<BookResponseDto> getAllBooks();

    void validateIsbnForRegistration(String isbn);

    BookResponseDto getBookById(Long id);

    BookResponseDto updateBook(BookUpdateRequestDto request);

    void deleteBook(Long id);
}
