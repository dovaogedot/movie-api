package com.dovaogedot.kmdb.services.base;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;


public interface MovieService extends BaseService<Movie, Long> {
    Page<Movie> findByGenreId(long id, Pageable page);
    Page<Movie> findByActorId(long id, Pageable page);
    Page<Movie> findByReleaseYear(int year, Pageable page);

    Page<Genre> findGenresById(long id, Pageable page);
    void addGenres(long id, List<Long> genreIds);
    void removeGenre(long id, long genreId);

    Page<Actor> findActorsById(long id, Pageable page);
    void addActors(long id, List<Long> actorIds);
    void removeActor(long id, long actorId);
}
