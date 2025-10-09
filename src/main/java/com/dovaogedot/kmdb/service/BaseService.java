package com.dovaogedot.kmdb.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Base service for managing entities in KMDB.
 * 
 * @param <CreateT> request type for creating entities
 * @param <ReadT> response type for retrieving entities
 * @param <UpdateT> request type for updating entities
 */
public interface BaseService<CreateT, ReadT, UpdateT> {

    /**
     * Finds all entities and paginates them.
     * 
     * @param pageable pagination parameters
     * @return page of found entities
     */
    Page<ReadT> findAll(Pageable pageable);

    /**
     * Finds entity with given id.
     * 
     * @param id entity id
     * @return entity with given id
     */
    ReadT findById(long id);

    /**
     * Saves new entity.
     * 
     * @param entity entity to save
     * @return created entity
     */
    ReadT save(CreateT entity);

    /**
     * Saves all entities.
     * 
     * @param entities entities to save
     * @return created entities
     */
    Page<ReadT> saveAll(List<CreateT> entities);

    /**
     * Updates entity with given id with values from another entity.
     * 
     * @param id      id of entity to update
     * @param updates entity with desired changes
     * @return updated entity
     */
    ReadT updateById(long id, UpdateT entity);

    /**
     * Deletes entity with given id.
     * 
     * @param id entity id
     */
    void deleteById(long id);

    /**
     * Deletes entity with given id, removing all existing relations.
     * 
     * @param id entity id
     */
    void deleteByIdForce(long id);

}
