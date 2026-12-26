package com.sana.repository.memory;

import com.sana.repository.BorrowRepository;
import com.sana.model.Borrow;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("memory")
public class InMemoryBorrowRepository implements BorrowRepository {

    private final Map<Long, Borrow> loans = new LinkedHashMap<>();

    @Override
    public void save(Borrow loan) {
        if (loans.putIfAbsent(loan.getId(), loan) != null) {
            throw new IllegalArgumentException("Loan ID already exists.");
        }
    }

    @Override
    public List<Borrow> findAll() {
        return new ArrayList<>(loans.values());
    }

    @Override
    public Optional<Borrow> findById(Long id) {
        return Optional.ofNullable(loans.get(id));
    }

    @Override
    public boolean exists(Long id) {
        return loans.containsKey(id);
    }

    @Override
    public List<Borrow> findByBookId(Long bookId) {
        return loans.values().stream()
                .filter(loan -> loan.getBookId().equals(bookId))
                .toList();
    }

    @Override
    public List<Borrow> findByMemberId(Long memberId) {
        return loans.values().stream()
                .filter(loan -> loan.getMemberId().equals(memberId))
                .toList();
    }

    @Override
    public Optional<Borrow> findActiveLoanByBookId(Long bookId) {
        return loans.values().stream()
                .filter(loan -> loan.getBookId().equals(bookId))
                .filter(loan -> loan.getReturnDate() == null)
                .findFirst();
    }

    @Override
    public boolean update(Borrow loan) {
        if (!loans.containsKey(loan.getId())) {
            return false;
        }

        loans.put(loan.getId(), loan);
        return true;
    }
}