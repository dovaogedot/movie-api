package com.dovaogedot.kmdb.mapping.impl;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreUpdate;
import com.dovaogedot.kmdb.mapping.GenreMapper;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;

/**
 * MapStruct implementation of {@link GenreMapper}.
 */
@Mapper(componentModel = "spring")
public abstract class GenreMapperImpl implements GenreMapper {

    @Override
    @Mapping(target = "movies", ignore = true)
    public abstract Genre fromDto(GenreCreate dto);

    @Override
    public abstract GenreGet toDto(Genre entity);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "movies", ignore = true)
    public abstract Genre update(@MappingTarget Genre target, GenreUpdate source);

    protected String movieToString(Movie movie) {
        return movie.getTitle();
    }

}
