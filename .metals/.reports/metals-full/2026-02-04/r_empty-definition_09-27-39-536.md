error id: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java:_empty_/BookService#getById#orElseThrow#
file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java
empty definition using pc, found symbol in pc: _empty_/BookService#getById#orElseThrow#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1873
uri: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java
text:
```scala
package io.nology.library.book;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.nology.library.book.dtos.CreateBookDto;
import io.nology.library.book.dtos.UpdateBookDto;
import io.nology.library.book.entities.Book;
import io.nology.library.common.exceptions.NotFoundException;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/books")
@Tag(name = "Books", description = "Book Endpoints")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> allBooks = this.bookService.getAllBooks();
        return ResponseEntity.ok(allBooks);
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody @Valid CreateBookDto body) {
        Book createdBook = this.bookService.createBook(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        Book foundBook = this.bookService.getById(id)
                .or@@ElseThrow(() -> new NotFoundException("Could not find book with id " + id));
        return ResponseEntity.ok(foundBook);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Book> updateBookById(@PathVariable Long id, @Valid @RequestBody UpdateBookDto body) {
        Book updatedBook = this.bookService.updateBookById(id, body);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        boolean isDeleted = this.bookService.deleteById(id);
        if (!isDeleted) {
            throw new NotFoundException("Could not find book with id " + id);
        }
        return ResponseEntity.noContent().build();
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/BookService#getById#orElseThrow#