
package com.sana.dto.book;

public class BookResponseDto {

    private final Long id;
    private final String title;
    private final String author;
    private final String isbn;
    private final int publicationYear;

    public BookResponseDto(
            Long id,
            String title,
            String author,
            String isbn,
            int publicationYear) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    @Override
    public String toString() {
        return "Book ID: " + id +
                "\nTitle: " + title +
                "\nAuthor: " + author +
                "\nISBN: " + isbn +
                "\nPublication Year: " + publicationYear;
    }
}
