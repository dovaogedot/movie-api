package com.dovaogedot.kmdb.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.mapping.ActorMapper;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.repositories.ActorRepository;

/**
 * Service for managing {@link Actor} entities
 */
@Service
public class ActorService extends KmdbService<Actor, ActorRepository, ActorMapper> {

    public ActorService(ActorRepository repository, ActorMapper mapper) {
        super(repository, mapper);
    }

    /**
     * Finds all actors with given name
     * 
     * @param name actor's name
     * @return list of actors
     */
    public List<Actor> findAllByName(String name) {
        return repository.findAllByName(name);
    }

}
