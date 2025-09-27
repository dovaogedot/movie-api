package com.dovaogedot.kmdb.dto;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.dovaogedot.kmdb.model.Actor;

@Mapper
public interface ActorMapper extends KmdbMapper<Actor, ActorPayload, ActorProjection> {
    ActorMapper INSTANCE = Mappers.getMapper(ActorMapper.class);
}
