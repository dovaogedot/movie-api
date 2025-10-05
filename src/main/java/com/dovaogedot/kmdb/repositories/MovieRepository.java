package com.dovaogedot.kmdb.repositories;

import java.util.List;

import org.springframework.stereotype.Repository;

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
    public List<Movie> findAllByGenresId(long id);

    /**
     * Finds movies in which starred actor with given id
     * 
     * @param id actor id
     * @return maybe list of movies
     */
    public List<Movie> findAllByActorsId(long id);

    /**
     * Finds movies which were released in given year
     * 
     * @param year year
     * @return maybe list of movies
     */
    public List<Movie> findAllByReleaseYear(int year);

}
