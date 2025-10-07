package com.dovaogedot.kmdb.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;

/**
 * CRUD repository for {@link Movie} entity.
 */
@Repository
public interface MovieRepository extends BaseRepository<Movie, Long> {

    /**
     * Finds movies which are of given genre.
     * 
     * @param id genre id
     * @return page of movies
     */
    public Page<Movie> findByGenresId(long id, Pageable page);

    /**
     * Finds movies in which starred actor with given id.
     * 
     * @param id actor id
     * @return page of movies
     */
    public Page<Movie> findByActorsId(long id, Pageable page);

    /**
     * Finds movies which were released in given year.
     * 
     * @param year release year
     * @return page of movies
     */
    public Page<Movie> findByReleaseYear(int year, Pageable page);

    /**
     * Finds genres of movie with given id.
     * 
     * @param id movie id
     * @return page of genres
     */
    @Query("SELECT g FROM Movie m JOIN m.genres g WHERE m.id = :id")
    public Page<Genre> findGenresByMovieId(long id, Pageable page);

    /**
     * Finds actors which starred in movie with given id.
     * 
     * @param id movie id
     * @return page of actors
     */
    @Query("SELECT a FROM Movie m JOIN m.actors a WHERE m.id = :id")
    public Page<Actor> findActorsByMovieId(long id, Pageable page);

    /**
     * Finds movies with title containing given string. Case insensitive.
     * 
     * @param title text to search for in movie titles
     * @return page of movies
     */
    public Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable page);

}
