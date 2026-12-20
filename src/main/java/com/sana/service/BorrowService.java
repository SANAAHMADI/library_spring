package com.sana.service;

import com.sana.dto.borrow.BorrowResponseDto;

import java.util.List;

public interface BorrowService {

    BorrowResponseDto borrowBook(Long bookId, Long memberId);

    BorrowResponseDto returnBook(Long loanId);

    List<BorrowResponseDto> getCurrentlyBorrowedBooks();

    List<BorrowResponseDto> getBookBorrowingHistory(Long bookId);

    List<BorrowResponseDto> getMemberBorrowingHistory(Long memberId);
}