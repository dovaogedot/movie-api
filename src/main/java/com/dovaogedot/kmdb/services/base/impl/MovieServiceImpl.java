package com.dovaogedot.kmdb.services.base.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.repositories.MovieRepository;
import com.dovaogedot.kmdb.services.base.MovieService;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.mapping.impl.MovieMapperImpl;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;

@Service
public class MovieServiceImpl extends BaseServiceImpl<Movie, Long> implements MovieService {

    private final MovieRepository repository;

    public MovieServiceImpl(MovieRepository repository, MovieMapperImpl mapper) {
        super(repository, mapper);
        this.repository = repository;
    }

    /**
     * @throws ResourceNotFoundException if no genre found with given id
     */
    @Override
    public Page<Movie> findByGenreId(long id, Pageable page) {
        getOtherById(Genre.class, id)
                .orElseThrow(ResourceNotFoundException::new);
        return repository.findByGenresId(id, page);
    }

    /**
     * @throws ResourceNotFoundException if no actor found with given id
     */
    @Override
    public Page<Movie> findByActorId(long id, Pageable page) {
        getOtherById(Actor.class, id)
                .orElseThrow(ResourceNotFoundException::new);
        return repository.findByActorsId(id, page);
    }

    @Override
    public Page<Movie> findByReleaseYear(int year, Pageable page) {
        return repository.findByReleaseYear(year, page);
    }

    /**
     * @throws ResourceNotFoundException if no movie found with given id
     */
    @Override
    public Page<Genre> findGenresById(long id, Pageable page) {
        repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
        return repository.findGenresByMovieId(id, page);
    }

    /**
     * @throws ResourceNotFoundException if no movie or genre found with given id
     */
    @Override
    public void addGenres(long id, List<Long> genreIds) {
        var movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        var genres = genreIds.stream()
                .map(gId -> getOtherById(Genre.class, gId)
                        .orElseThrow(() -> new ResourceNotFoundException("Genre with id " + gId + " not found")))
                .toList();

        movie.getGenres().addAll(genres);
        save(movie);
    }

    /**
     * @throws ResourceNotFoundException if no movie or genre found with given id
     */
    @Override
    public void removeGenre(long id, long genreId) {
        var movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        var genre = getOtherById(Genre.class, genreId)
                .orElseThrow(() -> new ResourceNotFoundException("Genre with id " + genreId + " not found"));

        movie.getGenres().remove(genre);
        save(movie);
    }

    /**
     * @throws ResourceNotFoundException if no movie found with given id
     */
    @Override
    public Page<Actor> findActorsById(long id, Pageable page) {
        repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
        return repository.findActorsByMovieId(id, page);
    }

    /**
     * @throws ResourceNotFoundException if no movie or actor found with given id
     */
    @Override
    public void addActors(long id, List<Long> actorIds) {
        var movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        var actors = actorIds.stream()
                .map(aId -> getOtherById(Actor.class, aId)
                        .orElseThrow(() -> new ResourceNotFoundException("Actor with id " + aId + " not found")))
                .toList();

        movie.getActors().addAll(actors);
        save(movie);
    }

    /**
     * @throws ResourceNotFoundException if no movie or actor found with given id
     */
    @Override
    public void removeActor(long id, long actorId) {
        var movie = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

        var actor = getOtherById(Actor.class, actorId)
                .orElseThrow(() -> new ResourceNotFoundException("Actor with id " + actorId + " not found"));

        movie.getActors().remove(actor);
        save(movie);
    }

    @Override
    public Page<Movie> searchByTitle(String title, Pageable page) {
        return repository.findByTitleContainingIgnoreCase(title, page);
    }

}
