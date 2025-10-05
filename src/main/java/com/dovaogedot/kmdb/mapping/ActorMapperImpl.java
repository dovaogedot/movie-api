package com.dovaogedot.kmdb.mapping;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.dto.ActorDTO;
import com.dovaogedot.kmdb.model.Actor;


/**
 * Mapper for {@link Actor} entity
 */
@Mapper(componentModel = "spring")
public interface ActorMapperImpl extends ActorMapper {

    ActorMapperImpl INSTANCE = Mappers.getMapper(ActorMapperImpl.class);

    /**
     * Converts request body to entity
     * @param payload request body
     * @return entity
     */
    @Override
    @Mapping(target = "movies", ignore = true)
    Actor fromDto(ActorDTO payload);

    /**
     * Converts entity to response body
     * @param entity entity
     * @return response body
     */
    @Override
    ActorDTO toDto(Actor actor);

    /**
     * Merges two entities ingoring null values
     * 
     * @param target entity into which changes will come
     * @param updates entity from which to pull changes
     * @return merged entity
     */
    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Actor patch(@MappingTarget Actor target, ActorDTO updates);
}
