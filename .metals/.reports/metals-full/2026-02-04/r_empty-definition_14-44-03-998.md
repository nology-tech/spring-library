error id: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookService.java:_empty_/BookRepository#saveAndFlush#
file://<WORKSPACE>/src/main/java/io/nology/library/book/BookService.java
empty definition using pc, found symbol in pc: _empty_/BookRepository#saveAndFlush#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1614
uri: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookService.java
text:
```scala
package io.nology.library.book;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import io.nology.library.book.dtos.CreateBookDto;
import io.nology.library.book.dtos.UpdateBookDto;
import io.nology.library.book.entities.Book;
import io.nology.library.genre.GenreService;
import io.nology.library.genre.entities.Genre;

@Service
class BookService {
    private final BookRepository bookRepository;
    private final ModelMapper mapper;
    private final GenreService genreService;

    public BookService(BookRepository bookRepository, ModelMapper mapper, GenreService genreService) {
        this.bookRepository = bookRepository;
        this.mapper = mapper;
        this.genreService = genreService;
    }

    public List<Book> getAllBooks() {
        return this.bookRepository.findAllWithGenre();
    }

    public Optional<Book> getById(Long id) {
        return this.bookRepository.findById(id);
    }

    public Book createBook(CreateBookDto data) throws IllegalArgumentException {

        Genre foundGenre = this.genreService.findById(data.getGenreId())
                .orElseThrow(() -> new IllegalArgumentException("Genre not found"));

        Book newBook = this.mapper.map(data, Book.class);
        // Book newBook = new Book();
        // newBook.setTitle(data.getTitle().trim());
        // newBook.setAuthor(data.getAuthor().trim());
        // newBook.setGenre(foundGenre);
        // newBook.setPublishedYear(data.getPublishedYear());
        // newBook.setGenre(foundGenre);
        this.bookRepository.@@saveAndFlush(newBook);
        return newBook;
    }

    public boolean deleteById(Long id) {
        var result = this.getById(id);
        if (result.isEmpty()) {
            return false;
        }
        this.bookRepository.deleteById(id);
        return true;

    }

    public Optional<Book> updateBookById(Long id, UpdateBookDto data) throws IllegalArgumentException {
        Book toUpdate = this.getById(id).orElse(null);
        if (toUpdate == null) {
            return Optional.empty();
        }

        if (data.getAuthor() != null) {
            toUpdate.setAuthor(data.getAuthor().trim());
        }
        if (data.getTitle() != null) {
            toUpdate.setTitle(data.getTitle().trim());
        }
        if (data.getPublishedYear() != null) {
            toUpdate.setPublishedYear(data.getPublishedYear());
        }
        if (data.getGenreId() != null) {
            Genre foundGenre = this.genreService.findById(data.getGenreId())
                    .orElseThrow(() -> new IllegalArgumentException("Genre not found"));
            toUpdate.setGenre(foundGenre);
        }

        // this.mapper.map(data, toUpdate);
        // toUpdate.setGenre(foundGenre);
        this.bookRepository.saveAndFlush(toUpdate);
        return Optional.of(toUpdate);

    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/BookRepository#saveAndFlush#