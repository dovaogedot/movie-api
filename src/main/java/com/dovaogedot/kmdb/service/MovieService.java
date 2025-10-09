package com.dovaogedot.kmdb.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieCreate;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieUpdate;
import com.dovaogedot.kmdb.model.Movie;

/**
 * Service for managing {@link Movie} entities.
 */
public interface MovieService extends BaseService<MovieCreate, MovieGet, MovieUpdate> {

    /**
     * Finds movies with genre with given id.
     * 
     * @param id genre id
     * @return page of movies
     */
    Page<MovieGet> findByGenresId(long id, Pageable pageable);

    /**
     * Finds movies released in given year.
     * 
     * @param year release year
     * @return page of movies
     */
    Page<MovieGet> findByReleaseYear(int year, Pageable pageable);

    /**
     * Finds movies with actor with given id.
     * 
     * @param id actor id
     * @return page of movies
     */
    Page<MovieGet> findByActorsId(long id, Pageable pageable);

    /**
     * Finds actors in given movie.
     * 
     * @param id movie id
     * @return page of actors in given movie
     */
    Page<ActorGet> findActorsByMoviesId(long id, Pageable pageable);

    /**
     * Searches movies by title.
     * 
     * @param title movie title
     * @return page of movies matching the search criteria
     */
    Page<MovieGet> searchByTitle(String title, Pageable pageable);

}
