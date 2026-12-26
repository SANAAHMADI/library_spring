
package com.sana.repository.memory;

import com.sana.repository.BookRepository;
import com.sana.model.Book;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("memory")
public class InMemoryBookRepository implements BookRepository {

    private final Map<Long, Book> books = new LinkedHashMap<>();

    @Override
    public void save(Book book) {

        if (books.putIfAbsent(book.getId(), book) != null) {
            throw new IllegalArgumentException(
                    "Book ID already exists"
            );
        }
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books.values());
    }

    @Override
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    @Override
    public boolean exists(Long id) {
        return books.containsKey(id);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return books.values()
                .stream()
                .filter(book -> book.getIsbn().equalsIgnoreCase(isbn))
                .findFirst();
    }

    @Override
    public boolean update(Book book) {
        if (!books.containsKey(book.getId())) {
            return false;
        }

        books.put(book.getId(), book);
        return true;
    }

    @Override
    public boolean deleteById(Long id) {
        return books.remove(id) != null;
    }
}
