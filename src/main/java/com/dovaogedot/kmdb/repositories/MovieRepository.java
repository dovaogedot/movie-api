package com.dovaogedot.kmdb.repositories;

import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.model.Movie;

@Repository
public interface MovieRepository extends KmdbRepository<Movie> {}
