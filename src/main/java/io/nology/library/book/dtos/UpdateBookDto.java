package io.nology.library.book.dtos;

import jakarta.validation.constraints.Min;

import jakarta.validation.constraints.Pattern;

public class UpdateBookDto {

    @Pattern(regexp = ".*\\S.*", message = "Title cannot be empty")
    private String title;
    @Pattern(regexp = ".*\\S.*", message = "Author cannot be empty")
    private String author;

    @Min(1455)
    private Integer publishedYear;

    @Min(1)
    private Long genreId;

    public Long getGenreId() {
        return genreId;
    }

    public void setGenreId(Long genreId) {
        this.genreId = genreId;
    }

    public UpdateBookDto() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(Integer publishedYear) {
        this.publishedYear = publishedYear;
    }

}
