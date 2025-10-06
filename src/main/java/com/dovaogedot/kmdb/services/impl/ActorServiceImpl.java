package com.dovaogedot.kmdb.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.mapping.impl.ActorMapperImpl;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.repositories.ActorRepository;
import com.dovaogedot.kmdb.services.ActorService;


/**
 * Service for managing {@link Actor} entities
 */
@Service
public class ActorServiceImpl extends BaseServiceImpl<Actor, Long> implements ActorService {

    private final ActorRepository repository;

    public ActorServiceImpl(ActorRepository repository, ActorMapperImpl mapper) {
        super(repository, mapper);
        this.repository = repository;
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
