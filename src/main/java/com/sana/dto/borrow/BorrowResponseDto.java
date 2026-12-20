
package com.sana.dto.borrow;

import java.time.LocalDate;

public class BorrowResponseDto {

    private final Long id;
    private final Long bookId;
    private final Long memberId;
    private final LocalDate borrowDate;
    private final LocalDate returnDate;

    public BorrowResponseDto(
            Long id,
            Long bookId,
            Long memberId,
            LocalDate borrowDate,
            LocalDate returnDate) {

        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public Long getId() {
        return id;
    }

    public Long getBookId() {
        return bookId;
    }

    public Long getMemberId() {
        return memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }
}
