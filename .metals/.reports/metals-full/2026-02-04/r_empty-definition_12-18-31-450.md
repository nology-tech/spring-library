error id: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java:_empty_/NotFoundException#`<init>`#
file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java
empty definition using pc, found symbol in pc: _empty_/NotFoundException#`<init>`#
found definition using semanticdb; symbol io/nology/library/book/BookController#bookService.
empty definition using fallback
non-local guesses:

offset: 2621
uri: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java
text:
```scala
package io.nology.library.book;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.nology.library.book.dtos.BookResponseDto;
import io.nology.library.book.dtos.CreateBookDto;
import io.nology.library.book.dtos.UpdateBookDto;
import io.nology.library.book.entities.Book;
import io.nology.library.common.exceptions.BadRequestException;
import io.nology.library.common.exceptions.NotFoundException;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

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
    public ResponseEntity<List<BookResponseDto>> getAllBooks() {
        List<Book> allBooks = this.bookService.getAllBooks();
        var responses = allBooks.stream().map(BookResponseDto::fromEntity).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody @Valid CreateBookDto body) {
        try {
            Book createdBook = this.bookService.createBook(body);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
        } catch (IllegalArgumentException e) {
            throw new BadRequestException(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> getById(@PathVariable Long id) {
        Book foundBook = this.bookService.getById(id)
                .orElseThrow(() -> new NotFoundException("Could not find book with id " + id));
        BookResponseDto response = BookResponseDto.fromEntity(foundBook);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBookById(@PathVariable Long id,
            @Valid @RequestBody UpdateBookDto body) {
        try {
            Book updatedBook = this.boo@@kService.updateBookById(id, body)
                    .orElseThrow(() -> new NotFoundException("Could not find book with id " + id));
            return ResponseEntity.ok(BookResponseDto.fromEntity(updatedBook));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException(e.getMessage());
        }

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

empty definition using pc, found symbol in pc: _empty_/NotFoundException#`<init>`#