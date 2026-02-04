error id: file://<WORKSPACE>/src/main/java/io/nology/library/config/ModelMapperConfiguration.java:
file://<WORKSPACE>/src/main/java/io/nology/library/config/ModelMapperConfiguration.java
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1119
uri: file://<WORKSPACE>/src/main/java/io/nology/library/config/ModelMapperConfiguration.java
text:
```scala
package io.nology.library.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.nology.library.book.dtos.CreateBookDto;
import io.nology.library.book.dtos.UpdateBookDto;
import io.nology.library.book.entities.Book;

@Configuration
class ModelMapperConfiguration {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration()
                .setSkipNullEnabled(true)
                .setPreferNestedProperties(false)
                .setMatchingStrategy(MatchingStrategies.STRICT);

        // mapper.typeMap(String.class, String.class).setConverter(new
        // StringTrimConverter());
        mapper.addConverter(ctx -> {
            String source = ctx.getSource();
            return source == null ? null : source.trim();
        }, String.class, String.class);

        mapper.createTypeMap(UpdateBookDto.class, Book.class)
                .addMappings(m -> m.skip(Book::@@setGenre))
                .implicitMappings();

        mapper.createTypeMap(CreateBookDto.class, Book.class)
                .addMappings(m -> m.skip(Book::setGenre))
                .implicitMappings();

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

empty definition using pc, found symbol in pc: 