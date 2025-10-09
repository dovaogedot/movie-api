package com.dovaogedot.kmdb.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.dovaogedot.kmdb.dto.ActorDTO.ActorCreate;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorUpdate;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieGet;
import com.dovaogedot.kmdb.model.Actor;

/**
 * Service for managing {@link Actor} entities.
 */
public interface ActorService extends BaseService<ActorCreate, ActorGet, ActorUpdate> {

    /**
     * Finds all actors with given name.
     * 
     * @param name actor's name
     * @return page of actors
     */
    Page<ActorGet> findByName(String name, Pageable pageable);

    /**
     * Finds all movies associated with a given actor.
     * 
     * @param id actor's id
     * @return page of movies associated with the actor
     */
    Page<MovieGet> findMoviesByActorId(long id, Pageable pageable);

    /**
     * Searches for actors whose name contains the given string.
     * 
     * @param name actor's name to search for
     * @return page of actors matching the search criteria
     */
    Page<ActorGet> searchByName(String name, Pageable pageable);

}
