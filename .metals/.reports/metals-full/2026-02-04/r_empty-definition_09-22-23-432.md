error id: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookService.java:java/util/Optional#isEmpty().
file://<WORKSPACE>/src/main/java/io/nology/library/book/BookService.java
empty definition using pc, found symbol in pc: java/util/Optional#isEmpty().
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1422
uri: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookService.java
text:
```scala
package io.nology.library.book;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import io.nology.library.book.dtos.CreateBookDto;
import io.nology.library.book.dtos.UpdateBookDto;
import io.nology.library.book.entities.Book;
import jakarta.validation.Valid;

@Service
class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return this.bookRepository.findAll();
    }

    public Optional<Book> getById(Long id) {
        return this.bookRepository.findById(id);
    }

    public Book createBook(CreateBookDto data) {
        Book newBook = new Book();
        newBook.setTitle(data.getTitle().trim());
        newBook.setAuthor(data.getAuthor().trim());
        newBook.setGenre(data.getGenre());
        newBook.setPublishedYear(data.getPublishedYear());
        this.bookRepository.saveAndFlush(newBook);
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

    public Optional<Book> updateBookById(Long id, UpdateBookDto data) {
               var result = this.getById(id);
        if (result.isE@@mpty()) {
            return false;
        }
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/util/Optional#isEmpty().