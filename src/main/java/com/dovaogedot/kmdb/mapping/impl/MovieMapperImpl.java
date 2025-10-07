package com.dovaogedot.kmdb.mapping.impl;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.mapping.MovieMapper;
import com.dovaogedot.kmdb.model.Movie;

/**
 * MapStruct implementation of {@link MovieMapper} interface.
 */
@Mapper(componentModel = "spring")
public interface MovieMapperImpl extends MovieMapper {

    MovieMapperImpl INSTANCE = Mappers.getMapper(MovieMapperImpl.class);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Movie patch(@MappingTarget Movie target, Movie source);
}
