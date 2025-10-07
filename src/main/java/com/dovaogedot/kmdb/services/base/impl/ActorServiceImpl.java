package com.dovaogedot.kmdb.services.base.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.mapping.impl.ActorMapperImpl;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.repositories.ActorRepository;
import com.dovaogedot.kmdb.services.base.ActorService;

@Service
public class ActorServiceImpl extends BaseServiceImpl<Actor, Long> implements ActorService {

    private final ActorRepository repository;

    public ActorServiceImpl(ActorRepository repository, ActorMapperImpl mapper) {
        super(repository, mapper);
        this.repository = repository;
    }

    @Override
    public Page<Actor> findByName(String name, Pageable page) {
        return repository.findByNameIgnoreCase(name, page);
    }

    @Override
    public Page<Actor> searchByName(String name, Pageable page) {
        return repository.findByNameContainingIgnoreCase(name, page);
    }

}
