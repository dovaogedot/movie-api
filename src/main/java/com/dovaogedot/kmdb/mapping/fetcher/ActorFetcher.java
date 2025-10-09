package com.dovaogedot.kmdb.mapping.fetcher;

import org.springframework.stereotype.Component;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.repository.ActorRepository;

@Component
public class ActorFetcher extends Fetcher<Actor> {

    public ActorFetcher(ActorRepository repository) {
        super(repository);
    }

}
