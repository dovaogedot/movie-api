package com.dovaogedot.kmdb.services.base.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.mapping.impl.ActorMapperImpl;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.repositories.ActorRepository;
import com.dovaogedot.kmdb.services.base.ActorService;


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
    @Override
    public Page<Actor> findByName(String name, Pageable page) {
        return repository.findByName(name, page);
    }

}
