package com.dovaogedot.kmdb.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.dto.ActorPayload;
import com.dovaogedot.kmdb.dto.ActorProjection;
import com.dovaogedot.kmdb.model.Actor;


/**
 * Mapper for {@link Actor} entity
 */
@Mapper(componentModel = "spring")
public interface ActorMapper extends KmdbMapper<Actor, ActorPayload, ActorProjection> {

    ActorMapper INSTANCE = Mappers.getMapper(ActorMapper.class);
    
}
