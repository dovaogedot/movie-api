package com.dovaogedot.kmdb.mapping.impl;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.mapping.ActorMapper;
import com.dovaogedot.kmdb.model.Actor;

/**
 * MapStruct implementation of {@link ActorMapper} interface.
 */
@Mapper(componentModel = "spring")
public interface ActorMapperImpl extends ActorMapper {

    ActorMapperImpl INSTANCE = Mappers.getMapper(ActorMapperImpl.class);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Actor patch(@MappingTarget Actor target, Actor updates);
}
