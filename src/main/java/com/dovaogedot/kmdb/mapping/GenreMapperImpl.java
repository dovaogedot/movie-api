package com.dovaogedot.kmdb.mapping;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.model.Genre;


/**
 * Mapper for {@link Genre} entity
 */
@Mapper(componentModel = "spring")
public interface GenreMapperImpl extends GenreMapper {

    GenreMapperImpl INSTANCE = Mappers.getMapper(GenreMapperImpl.class);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Genre patch(@MappingTarget Genre target, Genre updates);
}
