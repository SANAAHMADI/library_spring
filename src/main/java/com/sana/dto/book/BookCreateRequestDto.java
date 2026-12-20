
package com.sana.dto.book;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookCreateRequestDto {

    @NotBlank
    private final String title;

    @NotBlank
    private final String author;

    @NotBlank
    private final String isbn;

    @NotBlank
    @Min(1)
    private final int publicationYear;

    @JsonCreator
    public BookCreateRequestDto(
            @JsonProperty("title") String title,
            @JsonProperty("author") String author,
            @JsonProperty("isbn") String isbn,
            @JsonProperty("publicationYear") int publicationYear) {

        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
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
}
