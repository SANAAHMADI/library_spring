
package com.sana.controller;

import com.sana.dto.book.BookCreateRequestDto;
import com.sana.dto.book.BookResponseDto;
import com.sana.dto.book.BookUpdateRequestDto;
import com.sana.service.BookService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponseDto> registerBook(
            @Valid @RequestBody BookCreateRequestDto request) {

        BookResponseDto response = bookService.registerBook(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getAllBooks() {

        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getBookById(
            @PathVariable Long id) {

        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PutMapping
    public ResponseEntity<BookResponseDto> updateBook(
            @Valid @RequestBody BookUpdateRequestDto request) {

        return ResponseEntity.ok(bookService.updateBook(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(
            @PathVariable Long id) {

        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }
}
