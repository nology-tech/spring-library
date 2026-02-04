error id: file://<WORKSPACE>/src/main/java/io/nology/library/book/dtos/UpdateBookDto.java:java/lang/String#
file://<WORKSPACE>/src/main/java/io/nology/library/book/dtos/UpdateBookDto.java
empty definition using pc, found symbol in pc: java/lang/String#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 484
uri: file://<WORKSPACE>/src/main/java/io/nology/library/book/dtos/UpdateBookDto.java
text:
```scala
package io.nology.library.book.dtos;

import io.nology.library.book.entities.Book.Genre;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class UpdateBookDto {
   
    @Pattern(regexp = ".*\\S.*", message = "Title cannot be empty")
    private String title;
    @Pattern(regexp = ".*\\S.*", message = "Title cannot be empty")
    private St@@ring author;
    
    @Min(1455)
    private Integer publishedYear;

    private Genre genre;
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/String#