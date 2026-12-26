
package com.sana.repository.csv;

import com.sana.repository.BookRepository;
import com.sana.model.Book;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("csv")
public class CsvBookRepository implements BookRepository {

    private final File file;

    public CsvBookRepository(@Value("${library.csv.directory:./data}") String directoryPath) {
        File directory = new File(directoryPath);

        if (!directory.exists() && !directory.mkdirs()) {
            throw new IllegalStateException(
                    "Could not create directory: " + directory.getAbsolutePath()
            );
        }

        this.file = new File(directory, "books.csv");

        initializeFile();
    }

    private void initializeFile() {
        if (!file.exists()) {
            try (FileWriter writer = new FileWriter(file)) {
                CsvFileHandler.write(
                        writer,
                        java.util.Collections.singletonList(new String[]{
                                "id", "title", "author",
                                "isbn", "publicationYear"
                        })
                );
            } catch (IOException e) {
                throw new RuntimeException(
                        "Could not initialize books.csv", e
                );
            }
        }
    }

    @Override
    public void save(Book book) {

        if (exists(book.getId())) {
            throw new IllegalArgumentException("Book ID already exists");
        }

        List<Book> books = findAll();
        books.add(book);
        writeAll(books);
    }

    @Override
    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();

        try {
            List<String[]> rows = CsvFileHandler.read(
                    new FileReader(file)
            );

            // Radif aval header ast
            for (int i = 1; i < rows.size(); i++) {
                String[] data = rows.get(i);

                Book book = new Book(
                        Long.parseLong(data[0]),
                        data[1],
                        data[2],
                        data[3],
                        Integer.parseInt(data[4])
                );

                books.add(book);
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not read books.csv", e);
        }

        return books;
    }

    @Override
    public Optional<Book> findById(Long id) {
        return findAll().stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    @Override
    public boolean exists(Long id) {
        return findAll().stream()
                .anyMatch(book -> book.getId().equals(id));
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {

        if (isbn == null) {
            return Optional.empty();
        }

        String normalizedIsbn = isbn.replaceAll("[-\\s]", "");

        return findAll().stream()
                .filter(book -> book.getIsbn()
                        .replaceAll("[-\\s]", "")
                        .equalsIgnoreCase(normalizedIsbn))
                .findFirst();
    }

    @Override
    public boolean update(Book book) {
        List<Book> books = findAll();

        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(book.getId())) {
                books.set(i, book);
                writeAll(books);
                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteById(Long id) {
        List<Book> books = findAll();

        boolean removed = books.removeIf(
                book -> book.getId().equals(id)
        );

        if (removed) {
            writeAll(books);
        }

        return removed;
    }

    private void writeAll(List<Book> books) {
        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                "id", "title", "author",
                "isbn", "publicationYear"
        });

        for (Book book : books) {
            rows.add(new String[]{
                    String.valueOf(book.getId()),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getIsbn(),
                    String.valueOf(book.getPublicationYear())
            });
        }

        try {
            CsvFileHandler.write(
                    new FileWriter(file),
                    rows
            );
        } catch (Exception e) {
            throw new RuntimeException("Could not write books.csv", e);
        }
    }
}
