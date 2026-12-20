
package com.sana.controller;

import com.sana.dto.borrow.BorrowResponseDto;
import com.sana.service.BorrowService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping
    public ResponseEntity<BorrowResponseDto> borrowBook(
            @RequestParam Long bookId,
            @RequestParam Long memberId) {

        BorrowResponseDto response =
                borrowService.borrowBook(bookId, memberId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{loanId}/return")
    public ResponseEntity<BorrowResponseDto> returnBook(
            @PathVariable Long loanId) {

        return ResponseEntity.ok(
                borrowService.returnBook(loanId)
        );
    }

    @GetMapping("/active")
    public ResponseEntity<List<BorrowResponseDto>> getCurrentlyBorrowedBooks() {

        return ResponseEntity.ok(
                borrowService.getCurrentlyBorrowedBooks()
        );
    }

    @GetMapping("/books/{bookId}/history")
    public ResponseEntity<List<BorrowResponseDto>> getBookBorrowingHistory(
            @PathVariable Long bookId) {

        return ResponseEntity.ok(
                borrowService.getBookBorrowingHistory(bookId)
        );
    }

    @GetMapping("/members/{memberId}/history")
    public ResponseEntity<List<BorrowResponseDto>> getMemberBorrowingHistory(
            @PathVariable Long memberId) {

        return ResponseEntity.ok(
                borrowService.getMemberBorrowingHistory(memberId)
        );
    }
}
