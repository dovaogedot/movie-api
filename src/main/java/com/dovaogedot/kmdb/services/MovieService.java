package com.dovaogedot.kmdb.services;

import java.util.List;

import com.dovaogedot.kmdb.dto.MovieDTO;
import com.dovaogedot.kmdb.model.Movie;


public interface MovieService extends BaseService<Movie, Long, MovieDTO> {
    List<Movie> getByGenreId(long id);
    List<Movie> getByActorId(long id);
    List<Movie> getByReleaseYear(int year);

    void addGenres(long id, List<Long> genreIds);
    void deleteGenre(long id, long genreId);

    void addActors(long id, List<Long> actorIds);
    void deleteActor(long id, long actorId);
}
