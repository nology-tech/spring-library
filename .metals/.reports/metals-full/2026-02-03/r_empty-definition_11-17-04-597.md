error id: file://<WORKSPACE>/src/main/java/io/nology/library/common/exceptions/NotFoundException.java:_empty_/HttpStatus#
file://<WORKSPACE>/src/main/java/io/nology/library/common/exceptions/NotFoundException.java
empty definition using pc, found symbol in pc: _empty_/HttpStatus#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 308
uri: file://<WORKSPACE>/src/main/java/io/nology/library/common/exceptions/NotFoundException.java
text:
```scala
package io.nology.library.common.exceptions;

import org.springframework.http.HttpStatus;

public class NotFoundException extends RuntimeException {
    private final HttpStatus status = HttpStatus.NOT_FOUND;

    public NotFoundException(String message) {
        super(message);
    }

    public HttpStatu@@s getStatus() {
        return status;
    }

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/HttpStatus#