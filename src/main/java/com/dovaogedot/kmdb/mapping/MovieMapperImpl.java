package com.dovaogedot.kmdb.mapping;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.dto.MovieDTO;
import com.dovaogedot.kmdb.model.Movie;


/**
 * Mapper for {@link Movie} entity
 */
@Mapper(componentModel = "spring")
public interface MovieMapperImpl extends MovieMapper {

    MovieMapperImpl INSTANCE = Mappers.getMapper(MovieMapperImpl.class);

    /**
     * Converts request body to entity
     * @param payload request body
     * @return entity
     */
    @Override
    @Mapping(target = "genres", ignore = true)
    @Mapping(target = "actors", ignore = true)
    Movie fromDto(MovieDTO payload);

    /**
     * Converts entity to response body
     * @param entity entity
     * @return response body
     */
    @Override
    MovieDTO toDto(Movie movie);

    /**
     * Merges two entities ignoring null values
     * 
     * @param target entity into which changes will come
     * @param source entity from which to pull changes
     * @return merged entity
     */

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Movie patch(@MappingTarget Movie target, MovieDTO source);
}
