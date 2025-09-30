package com.dovaogedot.kmdb.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.dto.GenrePayload;
import com.dovaogedot.kmdb.dto.GenreProjection;
import com.dovaogedot.kmdb.model.Genre;


/**
 * Mapper for {@link Genre} entity
 */
@Mapper(componentModel = "spring")
public interface GenreMapper extends KmdbMapper<Genre, GenrePayload, GenreProjection> {

    GenreMapper INSTANCE = Mappers.getMapper(GenreMapper.class);
    
}
