package com.dovaogedot.kmdb.services.base;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;

/**
 * Service for managing {@link Movie} entities.
 */
public interface MovieService extends BaseService<Movie, Long> {

    /**
     * Finds movies with genre with given id.
     * 
     * @param id genre id
     * @return page of movies
     */
    Page<Movie> findByGenreId(long id, Pageable page);

    /**
     * Finds movies with actor with given id.
     * 
     * @param id actor id
     * @return page of movies
     */
    Page<Movie> findByActorId(long id, Pageable page);

    /**
     * Finds movies released in given year.
     * 
     * @param year release year
     * @return page of movies
     */
    Page<Movie> findByReleaseYear(int year, Pageable page);

    /**
     * Finds genres of movie with given id.
     * 
     * @param id movie id
     * @return page of genres
     */
    Page<Genre> findGenresById(long id, Pageable page);

    /**
     * Adds genre to movie's genre list.
     * 
     * @param id       movie id
     * @param genreIds page of genre ids
     */
    void addGenres(long id, List<Long> genreIds);

    /**
     * Deletes genre from movie's genre list.
     * 
     * @param id      movie id
     * @param genreId genre id
     */
    void removeGenre(long id, long genreId);

    /**
     * Finds actors of movie with given id.
     * 
     * @param id movie id
     * @return page of actors
     */
    Page<Actor> findActorsById(long id, Pageable page);

    /**
     * Adds actors to movie's actor list.
     * 
     * @param id       movie id
     * @param actorIds list of actor ids
     */
    void addActors(long id, List<Long> actorIds);

    /**
     * Deletes actor from movie's actor list.
     * 
     * @param id      movie id
     * @param actorId actor id
     */
    void removeActor(long id, long actorId);

    /**
     * Searches movies by title.
     * 
     * @param title movie title
     * @return page of movies matching the search criteria
     */
    Page<Movie> searchByTitle(String title, Pageable page);

}
