package com.dovaogedot.kmdb.dto;

import org.mapstruct.BeanMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

public interface KmdbMapper<Entity, PayloadType, ProjectionType> {
    Entity toEntity(PayloadType payload);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Entity update(@MappingTarget Entity target, Entity updates);

    ProjectionType toProjection(Entity entity);
}
