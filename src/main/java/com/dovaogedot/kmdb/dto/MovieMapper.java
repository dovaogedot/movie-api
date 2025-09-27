package com.dovaogedot.kmdb.dto;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.model.Movie;

@Mapper
public interface MovieMapper extends KmdbMapper<Movie, MoviePayload, MovieProjection> {
    MovieMapper INSTANCE = Mappers.getMapper(MovieMapper.class);
}
