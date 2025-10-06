package com.dovaogedot.kmdb.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;


/**
 * CRUD repository for {@link Movie} entity
 */
@Repository
public interface MovieRepository extends BaseRepository<Movie, Long> {

    /**
     * Finds movies which are of given genre
     * 
     * @param id genre id
     * @return maybe list of movies
     */
    public Page<Movie> findByGenresId(long id, Pageable page);

    /**
     * Finds movies in which starred actor with given id
     * 
     * @param id actor id
     * @return maybe list of movies
     */
    public Page<Movie> findByActorsId(long id, Pageable page);

    /**
     * Finds movies which were released in given year
     * 
     * @param year year
     * @return maybe list of movies
     */
    public Page<Movie> findByReleaseYear(int year, Pageable page);

    @Query("SELECT g FROM Movie m JOIN m.genres g WHERE m.id = :id")
    public Page<Genre> findGenresById(long id, Pageable page);

    @Query("SELECT a FROM Movie m JOIN m.actors a WHERE m.id = :id")
    public Page<Actor> findActorsById(long id, Pageable page);
}
