package com.dovaogedot.kmdb.services.base;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Base service for managing entities in KMDB.
 * 
 * @param <T>  entity being managed
 * @param <ID> type of entity's ID
 */
public interface BaseService<T, ID> {

    /**
     * Finds all entities and paginates them.
     * 
     * @param page pagination parameters
     * @return page of found entities
     */
    Page<T> getAll(Pageable page);

    /**
     * Finds entity with given id.
     * 
     * @param id entity id
     * @return entity with given id
     */
    T getById(ID id);

    /**
     * Saves new entity.
     * 
     * @param entity entity to save
     * @return created entity
     */
    T save(T entity);

    /**
     * Saves all entities.
     * 
     * @param entities entities to save
     * @return created entities
     */
    List<T> saveAll(List<T> entities);

    /**
     * Updates entity with given id with values from another entity.
     * 
     * @param id      id of entity to update
     * @param updates entity with desired changes
     * @return updated entity
     */
    T updateById(ID id, T entity);

    /**
     * Deletes entity with given id.
     * 
     * @param id entity id
     */
    void deleteById(ID id);

    /**
     * Deletes entity with given id, removing all existing relations.
     * 
     * @param id entity id
     */
    void deleteByIdForce(ID id);

}
