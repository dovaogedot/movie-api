package com.dovaogedot.kmdb.services;


import java.util.List;

import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.mapping.MovieMapper;
import com.dovaogedot.kmdb.repositories.MovieRepository;

import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;


/**
 * Service for managing {@link Movie} entities
 */
@Service
public class MovieService extends KmdbService<Movie, MovieRepository, MovieMapper>{

    public MovieService(MovieRepository repository, MovieMapper mapper) {
        super(repository, mapper);
    }

    /**
     * Finds movies with genre with given id
     * 
     * @param id genre id
     * @return list of movies
     * 
     * @throws ResourceNotFoundException if no genre found with given id
     */
    public List<Movie> getByGenreId(long id) {
        getOtherById(Genre.class, id)
                .orElseThrow(ResourceNotFoundException::new);
        
        return repository.findAllByGenresId(id);
    }

    /**
     * Finds movies with actor with given id
     * 
     * @param id actor id
     * @return list of movies
     * 
     * @throws ResourceNotFoundException if no actor found with given id
     */
    public List<Movie> getByActorId(long id) {
        getOtherById(Actor.class, id)
                .orElseThrow(ResourceNotFoundException::new);
        
        return repository.findAllByActorsId(id);
    }

    /**
     * Finds movies released in given year
     * 
     * @param year release year
     * @return list of movies
     */
    public List<Movie> getByReleaseYear(int year) {
        return repository.findAllByReleaseYear(year);
    }

    /**
     * Adds genre to movie's genre list
     * 
     * @param id movie id
     * @param genreIds list of genre ids
     * @return updated movie
     * 
     * @throws ResourceNotFoundException if no movie or genre found with given id
     */
    public Movie addGenres(long id, List<Long> genreIds) {
        var movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        var genres = genreIds.stream()
                .map(gId -> getOtherById(Genre.class, gId)
                        .orElseThrow(() -> new ResourceNotFoundException("Genre with id " + gId + " not found")))
                .toList();

        movie.getGenres().addAll(genres);

        return repository.save(movie);
    }

    /**
     * Deletes genre from movie's genre list
     * 
     * @param id movie id
     * @param genreId genre id
     * @return updated movie
     * 
     * @throws ResourceNotFoundException if no movie or genre found with given id
     */
    public Movie deleteGenre(long id, long genreId) {
        var movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        var genre = getOtherById(Genre.class, genreId)
                .orElseThrow(() -> new ResourceNotFoundException("Genre with id " + genreId + " not found"));

        movie.getGenres().remove(genre);

        return repository.save(movie);
    }

    /**
     * Adds actors to movie's actor list
     * 
     * @param id movie id
     * @param actorIds list of actor ids
     * @return updated movie
     * 
     * @throws ResourceNotFoundException if no movie or actor found with given id
     */
    public Movie addActors(long id, List<Long> actorIds) {
        var movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        var actors = actorIds.stream()
                .map(aId -> getOtherById(Actor.class, aId)
                        .orElseThrow(() -> new ResourceNotFoundException("Actor with id " + aId + " not found")))
                .toList();

        movie.getActors().addAll(actors);

        return repository.save(movie);
    }

    /**
     * Deletes actor from movie's actor list
     * 
     * @param id movie id
     * @param actorId actor id
     * @return updated movie
     * 
     * @throws ResourceNotFoundException if no movie or actor found with given id
     */
    public Movie deleteActor(long id, long actorId) {
        var movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        var actor = getOtherById(Actor.class, actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor with id " + actorId + " not found"));

        movie.getActors().remove(actor);

        return repository.save(movie);
    }

}
