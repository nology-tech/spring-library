package io.nology.library.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.github.javafaker.Faker;

import io.nology.library.book.BookRepository;
import io.nology.library.book.entities.Book;
import io.nology.library.genre.GenreRepository;
import io.nology.library.genre.entities.Genre;

@Component
@Profile("dev")
class DataSeeder implements CommandLineRunner {

    private final BookRepository bookRepository;
    private final GenreRepository genreRepository;
    private final Faker faker = new Faker();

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
            for (int i = 0; i < 100; i++) {
                String randomAuthor = faker.book().author();
                Integer randomPublishedYear = faker.number().numberBetween(1455, 2026);
                Long randomGenreId = (long) faker.number().numberBetween(1, 8);
                String randomTitle = faker.book().title();
                Book randomBook = new Book();
                randomBook.setAuthor(randomAuthor);
                randomBook.setTitle(randomTitle);
                randomBook.setPublishedYear(randomPublishedYear);
                Genre randomGenre = new Genre();
                randomGenre.setId(randomGenreId);
                randomBook.setGenre(randomGenre);
                this.bookRepository.save(randomBook);
            }

        }
    }

}
