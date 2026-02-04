error id: file://<WORKSPACE>/src/main/java/io/nology/library/config/ModelMapperConfiguration.java:_empty_/ModelMapper#typeMap#
file://<WORKSPACE>/src/main/java/io/nology/library/config/ModelMapperConfiguration.java
empty definition using pc, found symbol in pc: _empty_/ModelMapper#typeMap#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 791
uri: file://<WORKSPACE>/src/main/java/io/nology/library/config/ModelMapperConfiguration.java
text:
```scala
package io.nology.library.config;

import org.modelmapper.ModelMapper;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.nology.library.book.dtos.UpdateBookDto;
import io.nology.library.book.entities.Book;

@Configuration
class ModelMapperConfiguration {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration().setSkipNullEnabled(true);
        // mapper.typeMap(String.class, String.class).setConverter(new
        // StringTrimConverter());
        mapper.addConverter(ctx -> {
            String source = ctx.getSource();
            return source == null ? null : source.trim();
        }, String.class, String.class);
        mapper.ty@@peMap(UpdateBookDto.class, Book.class).addMappings(m -> m.skip(Book::setGenre));
        return mapper;
    }

    // private class StringTrimConverter implements Converter<String, String> {

    // @Override
    // public String convert(MappingContext<String, String> context) {
    // if (context.getSource() == null) {
    // return null;
    // }
    // return context.getSource().trim();
    // }

    // }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/ModelMapper#typeMap#