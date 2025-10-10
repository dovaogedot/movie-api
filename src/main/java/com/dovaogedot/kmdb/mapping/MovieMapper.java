package com.dovaogedot.kmdb.mapping;

import com.dovaogedot.kmdb.dto.MovieDTO.MovieCreate;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieUpdate;
import com.dovaogedot.kmdb.model.Movie;

/**
 * Mapper of {@link Movie} entities.
 */
public interface MovieMapper extends BaseMapper<Movie, MovieCreate, MovieGet, MovieUpdate> {
}