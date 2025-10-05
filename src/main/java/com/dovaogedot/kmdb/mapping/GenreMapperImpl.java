package com.dovaogedot.kmdb.mapping;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.dto.GenreDTO;
import com.dovaogedot.kmdb.model.Genre;


/**
 * Mapper for {@link Genre} entity
 */
@Mapper(componentModel = "spring")
public interface GenreMapperImpl extends GenreMapper {

    GenreMapperImpl INSTANCE = Mappers.getMapper(GenreMapperImpl.class);

    /**
     * Converts request body to entity
     * @param payload request body
     * @return entity
     */
    @Override
    @Mapping(target = "movies", ignore = true)
    Genre fromDto(GenreDTO payload);

    /**
     * Converts entity to response body
     * @param entity entity
     * @return response body
     */
    @Override
    @Mapping(target = "id", source = "id")
    GenreDTO toDto(Genre movie);

    /**
     * Merges two entities ignoring null values
     * 
     * @param target entity into which changes will come
     * @param updates entity from which to pull changes
     * @return merged entity
     */
    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Genre patch(@MappingTarget Genre target, GenreDTO updates);
}
