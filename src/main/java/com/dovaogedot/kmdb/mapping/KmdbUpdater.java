package com.dovaogedot.kmdb.mapping;

import org.mapstruct.BeanMapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Merges two entities
 */
public interface KmdbUpdater<T> {

    /**
     * Merges two entities ingoring null values
     * 
     * @param target entity into which changes will come
     * @param updates entity from which to pull changes
     * @return merged entity
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    T update(@MappingTarget T target, T updates);
    
}
