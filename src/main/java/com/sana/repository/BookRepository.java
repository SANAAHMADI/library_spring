
package com.sana.repository;

import com.sana.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository {

    void save(Book book);

    List<Book> findAll();

    boolean exists(Long id);

    Optional<Book> findById(Long id);

    Optional<Book> findByIsbn(String isbn);

    boolean update(Book book);

    boolean deleteById(Long id);
}
