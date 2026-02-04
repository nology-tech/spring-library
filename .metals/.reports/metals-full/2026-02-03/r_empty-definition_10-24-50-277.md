error id: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java:_empty_/BookService#getAllBooks#
file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java
empty definition using pc, found symbol in pc: _empty_/BookService#getAllBooks#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 672
uri: file://<WORKSPACE>/src/main/java/io/nology/library/book/BookController.java
text:
```scala
package io.nology.library.book;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.nology.library.book.entities.Book;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> allBooks = this.bookService.getAll@@Books();
        return ResponseEntity.ok(allBooks);
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/BookService#getAllBooks#