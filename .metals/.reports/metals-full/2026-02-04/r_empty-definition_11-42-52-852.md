error id: file://<WORKSPACE>/src/main/java/io/nology/library/book/entities/Book.java:_empty_/FetchType#
file://<WORKSPACE>/src/main/java/io/nology/library/book/entities/Book.java
empty definition using pc, found symbol in pc: _empty_/FetchType#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 877
uri: file://<WORKSPACE>/src/main/java/io/nology/library/book/entities/Book.java
text:
```scala
package io.nology.library.book.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import io.nology.library.genre.entities.Genre;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String title;
    @Column
    private String author;
    @Column
    private Integer publishedYear;

    @ManyToOne(optional = false, fetch = FetchTyp@@e.EAGER)
    @JoinColumn(name = "genre_id")
    @JsonIgnoreProperties("books")
    private Genre genre;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/FetchType#