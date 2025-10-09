package com.dovaogedot.kmdb.mapping.fetcher;

import org.springframework.stereotype.Component;

import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.repository.GenreRepository;

@Component
public class GenreFetcher extends Fetcher<Genre> {

    public GenreFetcher(GenreRepository repository) {
        super(repository);
    }

}
