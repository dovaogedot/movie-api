package com.dovaogedot.kmdb.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.model.Actor;

/**
 * CRUD repository for {@link Actor} entity.
 */
@Repository
public interface ActorRepository extends BaseRepository<Actor, Long> {

    /**
     * Finds actor with given name.
     * 
     * @param name actor's name
     * @return maybe actor
     */
    public Optional<Actor> findByNameIgnoreCase(String name);

    /**
     * Finds actors with given name.
     * 
     * @param name actor's name
     * @return page of actors
     */
    public Page<Actor> findByNameIgnoreCase(String name, Pageable page);

    /**
     * Finds actors with name containing given string. Case insensitive.
     * 
     * @param title text to search for in actor names
     * @return page of actors
     */
    public Page<Actor> findByNameContainingIgnoreCase(String name, Pageable page);

}
