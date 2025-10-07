package com.dovaogedot.kmdb.mapping;

/**
 * Maps entities.
 *
 * @param <T> type of entity being mapped
 */
public interface BaseMapper<T> {
    /**
     * Merges two entities ignoring null values.
     * 
     * @param target  entity into which changes will come
     * @param updates entity from which to pull changes
     * @return merged entity
     */
    T patch(T target, T source);
}