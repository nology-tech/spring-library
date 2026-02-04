error id: file://<WORKSPACE>/src/main/java/io/nology/library/common/GlobalExceptionHandler.java:_empty_/BadRequestException#
file://<WORKSPACE>/src/main/java/io/nology/library/common/GlobalExceptionHandler.java
empty definition using pc, found symbol in pc: _empty_/BadRequestException#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 641
uri: file://<WORKSPACE>/src/main/java/io/nology/library/common/GlobalExceptionHandler.java
text:
```scala
package io.nology.library.common;

import io.nology.library.common.exceptions.BadRequestException;
import io.nology.library.common.exceptions.NotFoundException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<String> handleNotFoundException(NotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
    }

    @ExceptionHandler(BadRequestExcep@@tion.class)
    public ResponseEntity<String> handleBadRequestException(BadRequestException ex) {
        return new ResponseEntity<>(ex.getMessage(), ex.getStatus());
    }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/BadRequestException#