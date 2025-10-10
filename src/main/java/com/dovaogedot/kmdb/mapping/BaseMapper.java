package com.dovaogedot.kmdb.mapping;

/**
 * Mapper that maps to and from DTOs, and updates entities.
 * 
 * @param <T>      the type of entity
 * @param <TPost>  the type of DTO for creating entities
 * @param <TGet>   the type of DTO for presenting entities
 * @param <TPatch> the type of DTO for updating entities in a partial way
 */
public interface BaseMapper<T, TPost, TGet, TPatch> {
    T fromDto(TPost dto);
    TGet toDto(T entity);
    T update(T target, TPatch updates);
}
