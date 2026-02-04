error id: file://<WORKSPACE>/src/main/java/io/nology/library/config/DataSeeder.java:_empty_/Book#setPublishedYear#
file://<WORKSPACE>/src/main/java/io/nology/library/config/DataSeeder.java
empty definition using pc, found symbol in pc: _empty_/Book#setPublishedYear#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1939
uri: file://<WORKSPACE>/src/main/java/io/nology/library/config/DataSeeder.java
text:
```scala
package io.nology.library.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import io.nology.library.book.BookRepository;
import io.nology.library.book.entities.Book;
import io.nology.library.genre.GenreRepository;
import io.nology.library.genre.entities.Genre;

@Component
@Profile("dev")
class DataSeeder implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final GenreRepository genreRepository;

    public DataSeeder(BookRepository bookRepository, GenreRepository genreRepository) {
        this.bookRepository = bookRepository;
        this.genreRepository = genreRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if (this.genreRepository.count() == 0) {
            String[] genreNames = { "Fiction", "Non Fiction", "Science Fiction", "Fantasy", "Romance", "Horror",
                    "Comedy", "Psychology" };
            for (String genreName : genreNames) {
                Genre newGenre = new Genre();
                newGenre.setName(genreName);
                genreRepository.saveAndFlush(newGenre);
                System.out.println("Seeded " + genreName);
            }
        }
        if (bookRepository.count() == 0) {
            System.out.println("Creating books");
            Book thinkAgain = new Book();
            thinkAgain.setAuthor("Adam Grant");
            thinkAgain.setTitle("Think Again");
            thinkAgain.setPublishedYear(2021);
            Genre psychology = new Genre();
            psychology.setId(8L);
            thinkAgain.setGenre(psychology);
            bookRepository.saveAndFlush(thinkAgain);

            Book ancJustice = new Book();
            ancJustice.setTitle("Ancillary Justice");
            ancJustice.setAuthor("Ann Leckie");
            ancJustice.setPublishedYea@@r(2013);
            bookRepository.saveAndFlush(ancJustice);

        }
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/Book#setPublishedYear#