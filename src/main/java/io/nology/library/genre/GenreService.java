package io.nology.library.genre;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import io.nology.library.genre.entities.Genre;

@Service
public class GenreService {
    private final GenreRepository genreRepository;

    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    public Optional<Genre> findById(Long id) {
        return this.genreRepository.findById(id);
    }

    public List<Genre> findAll() {
        return this.genreRepository.findAll();
    }

}
