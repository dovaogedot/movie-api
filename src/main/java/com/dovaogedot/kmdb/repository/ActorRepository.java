package com.dovaogedot.kmdb.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Movie;

/**
 * CRUD repository for {@link Actor} entity.
 */
@Repository
public interface ActorRepository extends BaseRepository<Actor> {

    @Override
    default String getResourceName() {
        return "Actor";
    }

    /**
     * Finds actors with given name.
     * 
     * @param name actor's name
     * @return page of actors
     */
    Page<Actor> findByNameIgnoreCase(String name, Pageable pageable);

    /**
     * Finds actors with name containing given string. Case insensitive.
     * 
     * @param title text to search for in actor names
     * @return page of actors
     */
    Page<Actor> findByNameContainingIgnoreCase(String name, Pageable pageable);

    /**
     * Finds all actors associated with a given movie.
     * 
     * @param id movie's id
     * @return set of actors associated with the movie
     */
    Page<Actor> findActorsByMoviesId(long id, Pageable pageable);

    /**
     * Finds movies in which actor with given id starred.
     * 
     * @param id actor's id
     * @return page of movies
     */
    Page<Movie> findMoviesById(long id, Pageable pageable);

}
