package com.dovaogedot.kmdb.dto;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.model.Genre;

@Mapper
public interface GenreMapper extends KmdbMapper<Genre, GenrePayload, GenreProjection> {
    GenreMapper INSTANCE = Mappers.getMapper(GenreMapper.class);
}
