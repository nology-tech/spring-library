package io.nology.library.book.dtos;

import io.nology.library.book.entities.Book;

public record BookResponseDto(Long id, String title, String author, String genre, Integer publishedYear) {

    public static BookResponseDto fromEntity(Book bookEntity) {
        return new BookResponseDto(bookEntity.getId(), bookEntity.getTitle(), bookEntity.getAuthor(),
                bookEntity.getGenre().getName(),
                bookEntity.getPublishedYear());
    }
}
