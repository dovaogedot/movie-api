package com.dovaogedot.kmdb.services;

import java.util.List;

import com.dovaogedot.kmdb.model.Movie;


public interface MovieService extends BaseService<Movie, Long> {
    List<Movie> getByGenreId(long id);
    List<Movie> getByActorId(long id);
    List<Movie> getByReleaseYear(int year);

    void addGenres(long id, List<Long> genreIds);
    void removeGenre(long id, long genreId);

    void addActors(long id, List<Long> actorIds);
    void removeActor(long id, long actorId);
}
