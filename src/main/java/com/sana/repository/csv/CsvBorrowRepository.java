
package com.sana.repository.csv;

import com.sana.repository.BorrowRepository;
import com.sana.model.Borrow;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("csv")
public class CsvBorrowRepository implements BorrowRepository {

    private final File file;

    public CsvBorrowRepository(
            @Value("${library.csv.directory:./data}") String directoryPath) {
        File directory = new File(directoryPath);

        if (!directory.exists() && !directory.mkdirs()) {
            throw new IllegalStateException(
                    "Could not create directory: " + directory.getAbsolutePath()
            );
        }

        this.file = new File(directory, "loans.csv");

        initializeFile();
    }

    private void initializeFile() {
        if (!file.exists()) {
            try {
                CsvFileHandler.write(
                        new FileWriter(file),
                        java.util.Collections.singletonList(
                                new String[]{
                                        "id", "bookId", "memberId",
                                        "borrowDate", "returnDate"
                                }
                        )
                );
            } catch (Exception e) {
                throw new RuntimeException(
                        "Could not initialize loans.csv", e
                );
            }
        }
    }

    @Override
    public void save(Borrow loan) {
        if (exists(loan.getId())) {
            throw new IllegalArgumentException("Loan ID already exists.");
        }

        List<Borrow> loans = findAll();
        loans.add(loan);
        writeAll(loans);
    }

    @Override
    public List<Borrow> findAll() {
        List<Borrow> loans = new ArrayList<>();

        try {
            List<String[]> rows = CsvFileHandler.read(
                    new FileReader(file)
            );

            for (int i = 1; i < rows.size(); i++) {
                String[] data = rows.get(i);

                Borrow loan = new Borrow(
                        Long.parseLong(data[0]),
                        Long.parseLong(data[1]),
                        Long.parseLong(data[2]),
                        LocalDate.parse(data[3]),
                        data[4].isBlank()
                                ? null
                                : LocalDate.parse(data[4])
                );

                loans.add(loan);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Could not read loans.csv", e
            );
        }

        return loans;
    }

    @Override
    public Optional<Borrow> findById(Long id) {
        return findAll().stream()
                .filter(loan -> loan.getId().equals(id))
                .findFirst();
    }

    @Override
    public boolean exists(Long id) {
        return findAll().stream()
                .anyMatch(loan -> loan.getId().equals(id));
    }

    @Override
    public List<Borrow> findByBookId(Long bookId) {
        return findAll().stream()
                .filter(loan -> loan.getBookId().equals(bookId))
                .toList();
    }

    @Override
    public List<Borrow> findByMemberId(Long memberId) {
        return findAll().stream()
                .filter(loan -> loan.getMemberId().equals(memberId))
                .toList();
    }

    @Override
    public Optional<Borrow> findActiveLoanByBookId(Long bookId) {
        return findAll().stream()
                .filter(loan -> loan.getBookId().equals(bookId))
                .filter(loan -> loan.getReturnDate() == null)
                .findFirst();
    }

    @Override
    public boolean update(Borrow loan) {
        List<Borrow> loans = findAll();

        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getId().equals(loan.getId())) {
                loans.set(i, loan);
                writeAll(loans);
                return true;
            }
        }

        return false;
    }

    private void writeAll(List<Borrow> loans) {
        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                "id", "bookId", "memberId",
                "borrowDate", "returnDate"
        });

        for (Borrow loan : loans) {
            rows.add(new String[]{
                    String.valueOf(loan.getId()),
                    String.valueOf(loan.getBookId()),
                    String.valueOf(loan.getMemberId()),
                    loan.getBorrowDate().toString(),
                    loan.getReturnDate() == null
                            ? ""
                            : loan.getReturnDate().toString()
            });
        }

        try {
            CsvFileHandler.write(
                    new FileWriter(file),
                    rows
            );
        } catch (Exception e) {
            throw new RuntimeException(
                    "Could not write loans.csv", e
            );
        }
    }
}
