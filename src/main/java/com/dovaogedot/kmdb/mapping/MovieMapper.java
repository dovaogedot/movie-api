package com.dovaogedot.kmdb.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.dto.MoviePayload;
import com.dovaogedot.kmdb.dto.MovieProjection;
import com.dovaogedot.kmdb.model.Movie;


/**
 * Mapper for {@link Movie} entity
 */
@Mapper(componentModel = "spring")
public interface MovieMapper extends KmdbMapper<Movie, MoviePayload, MovieProjection> {

    MovieMapper INSTANCE = Mappers.getMapper(MovieMapper.class);
    
}
