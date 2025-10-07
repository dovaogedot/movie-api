package com.dovaogedot.kmdb.services.base;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.dovaogedot.kmdb.model.Actor;

/**
 * Service for managing {@link Actor} entities.
 */
public interface ActorService extends BaseService<Actor, Long> {

    /**
     * Finds all actors with given name.
     * 
     * @param name actor's name
     * @return page of actors
     */
    Page<Actor> findByName(String name, Pageable page);

    /**
     * Searches for actors whose name contains the given string.
     * 
     * @param name actor's name to search for
     * @return page of actors matching the search criteria
     */
    Page<Actor> searchByName(String name, Pageable page);

}
