error id: file://<WORKSPACE>/src/main/java/io/nology/library/LibraryApplication.java:_empty_/`<any>`#title#
file://<WORKSPACE>/src/main/java/io/nology/library/LibraryApplication.java
empty definition using pc, found symbol in pc: _empty_/`<any>`#title#
found definition using semanticdb; symbol io/nology/library/LibraryApplication#
empty definition using fallback
non-local guesses:

offset: 311
uri: file://<WORKSPACE>/src/main/java/io/nology/library/LibraryApplication.java
text:
```scala
package io.nology.library;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(ti@@tle = "Library API", version = "1.0", description = "Api for managing loans in a library"))
public class LibraryApplication {

	public static void main(String[] args) {
		SpringApplication.run(LibraryApplication.class, args);
	}

}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/`<any>`#title#