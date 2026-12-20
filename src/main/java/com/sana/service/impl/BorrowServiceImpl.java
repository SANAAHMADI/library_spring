
package com.sana.service.impl;

import com.sana.repository.BorrowRepository;
import com.sana.service.*;
import com.sana.service.BorrowService;
import com.sana.dto.borrow.BorrowResponseDto;
import com.sana.exception.LibraryExceptionHandler.LibraryException;
import com.sana.model.Borrow;
import com.sana.util.LibraryIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import java.time.LocalDate;
import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository loanRepository;
    private final LibraryIdGenerator idGenerator;
    private final BookService bookService;
    private final MemberService memberService;

    public BorrowServiceImpl(
            BorrowRepository loanRepository,
            @Qualifier("borrowIdGenerator") LibraryIdGenerator idGenerator,
            BookService bookService,
            MemberService memberService) {

        this.loanRepository = loanRepository;
        this.idGenerator = idGenerator;
        this.bookService = bookService;
        this.memberService = memberService;
    }

    @Override
    public BorrowResponseDto borrowBook(Long bookId, Long memberId) {

        bookService.validateBook(bookId);
        memberService.validateMember(memberId);

        if (loanRepository.findActiveLoanByBookId(bookId).isPresent()) {
            throw new LibraryException("Book is already borrowed.");
        }

        Borrow loan = new Borrow(
                idGenerator.nextId(),
                bookId,
                memberId,
                LocalDate.now(),
                null
        );

        loanRepository.save(loan);

        return new BorrowResponseDto(
                loan.getId(),
                loan.getBookId(),
                loan.getMemberId(),
                loan.getBorrowDate(),
                loan.getReturnDate()
        );
    }

    @Override
    public BorrowResponseDto returnBook(Long loanId) {

        Borrow loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new LibraryException("Loan not found with ID: " + loanId)
                );

        if (loan.getReturnDate() != null) {
            throw new LibraryException("This loan has already been returned.");
        }

        loan.setReturnDate(LocalDate.now());

        if (!loanRepository.update(loan)) {
            throw new LibraryException("Could not update loan with ID: " + loanId);
        }

        return new BorrowResponseDto(
                loan.getId(),
                loan.getBookId(),
                loan.getMemberId(),
                loan.getBorrowDate(),
                loan.getReturnDate()
        );
    }

    @Override
    public List<BorrowResponseDto> getCurrentlyBorrowedBooks() {
        return loanRepository.findAll()
                .stream()
                .filter(loan -> loan.getReturnDate() == null)
                .map(loan -> new BorrowResponseDto(
                        loan.getId(),
                        loan.getBookId(),
                        loan.getMemberId(),
                        loan.getBorrowDate(),
                        loan.getReturnDate()
                ))
                .toList();
    }

    @Override
    public List<BorrowResponseDto> getBookBorrowingHistory(Long bookId) {

        bookService.validateBook(bookId);

        return loanRepository.findByBookId(bookId)
                .stream()
                .map(loan -> new BorrowResponseDto(
                        loan.getId(),
                        loan.getBookId(),
                        loan.getMemberId(),
                        loan.getBorrowDate(),
                        loan.getReturnDate()
                ))
                .toList();
    }

    @Override
    public List<BorrowResponseDto> getMemberBorrowingHistory(Long memberId) {

        memberService.validateMember(memberId);

        return loanRepository.findByMemberId(memberId)
                .stream()
                .map(loan -> new BorrowResponseDto(
                        loan.getId(),
                        loan.getBookId(),
                        loan.getMemberId(),
                        loan.getBorrowDate(),
                        loan.getReturnDate()
                ))
                .toList();
    }
}
