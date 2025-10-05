package com.dovaogedot.kmdb.mapping;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.model.Actor;


/**
 * Mapper for {@link Actor} entity
 */
@Mapper(componentModel = "spring")
public interface ActorMapperImpl extends ActorMapper {

    ActorMapperImpl INSTANCE = Mappers.getMapper(ActorMapperImpl.class);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Actor patch(@MappingTarget Actor target, Actor updates);
}
