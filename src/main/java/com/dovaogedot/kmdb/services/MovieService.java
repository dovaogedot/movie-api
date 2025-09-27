package com.dovaogedot.kmdb.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.dto.MovieMapper;
import com.dovaogedot.kmdb.repositories.ActorRepository;
import com.dovaogedot.kmdb.repositories.GenreRepository;
import com.dovaogedot.kmdb.repositories.MovieRepository;


import com.dovaogedot.kmdb.exceptions.DeletionOfExistingRelationshipException;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;


@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private ActorRepository actorRepository;


    public Movie createMovie(Movie movie) {
        return movieRepository.save(movie);
    }


    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }


    public Movie getMovieById(long id) {
        return movieRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }


    public List<Movie> getMoviesByGenreId(long id) {
        return genreRepository.findById(id)
                .map(Genre::getMovies)
                .map(List::copyOf)
                .orElseThrow(ResourceNotFoundException::new);
    }


    public List<Movie> getMoviesByActorId(long id) {
        return actorRepository.findById(id)
                .map(Actor::getMovies)
                .map(List::copyOf)
                .orElseThrow(ResourceNotFoundException::new);
    }


    public Movie updateMovie(long movieId, Movie updates) {
        var movie = movieRepository.findById(movieId)
                .orElseThrow(ResourceNotFoundException::new);

        var updated = MovieMapper.INSTANCE.update(movie, updates);

        return updated;
    }


    public void deleteMovie(long movieId) {
        var movie = movieRepository.findById(movieId)
                .orElseThrow(ResourceNotFoundException::new);

        if (!movie.getGenres().isEmpty()) {
            throw new DeletionOfExistingRelationshipException("movies");
        }

        if (!movie.getActors().isEmpty()) {
            throw new DeletionOfExistingRelationshipException("actors");
        }

        movieRepository.deleteById(movieId);
    }
}
