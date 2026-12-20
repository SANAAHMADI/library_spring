
package com.sana.dto.book;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookUpdateRequestDto {

    @NotNull
    private final Long id;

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
    public BookUpdateRequestDto(
            @JsonProperty("id") Long id,
            @JsonProperty("title") String title,
            @JsonProperty("author") String author,
            @JsonProperty("isbn") String isbn,
            @JsonProperty("publicationYear") int publicationYear) {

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
}
