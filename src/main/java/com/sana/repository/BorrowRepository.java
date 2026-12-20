package com.sana.repository;

import com.sana.model.Borrow;

import java.util.List;
import java.util.Optional;

public interface BorrowRepository {

    void save(Borrow loan);

    List<Borrow> findAll();

    boolean exists(Long id);

    Optional<Borrow> findById(Long id);

    List<Borrow> findByBookId(Long bookId);

    List<Borrow> findByMemberId(Long memberId);

    Optional<Borrow> findActiveLoanByBookId(Long bookId);

    boolean update(Borrow loan);
}
