package com.dovaogedot.kmdb.services.base.impl;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.repositories.BaseRepository;
import com.dovaogedot.kmdb.services.base.BaseService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;

import com.dovaogedot.kmdb.exceptions.RelationExistsException;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.mapping.BaseMapper;
import com.dovaogedot.kmdb.model.BaseEntity;


/**
 * Base service for managing entities in KMDB
 * 
 * @param <T> entity being managed
 * @param <Repository> repository of these entities
 * @param <Updater> updater used to update entities
 * 
 * @see BaseEntity
 * @see BaseRepository
 * @see BaseUpdater
 */
@Service
@RequiredArgsConstructor
public abstract class BaseServiceImpl<T extends BaseEntity<ID>, ID> implements BaseService<T, ID> {

    private final BaseRepository<T, ID> repository;
    private final BaseMapper<T> mapper;

    @PersistenceContext
    protected EntityManager entityManager;


    /**
     * Saves new entity
     * 
     * @param entity entity to save
     * @return created entity
     */
    @Override
    public T save(T entity) {
        return repository.save(entity);
    }

    /**
     * Finds all entities and paginates them
     * 
     * @param page pagination parameters
     * @return page of found entities
     */
    @Override
    public Page<T> getAll(Pageable page) {
        return repository.findAll(page);
    }

    /**
     * Finds entity with given id
     * 
     * @param id entity id
     * @return entity with given id
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    @Override
    public T getById(ID id) {
        return repository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }

    /**
     * Updates entity with values from another entity
     * 
     * @param target entity to update
     * @param updates entity with desired changes
     * @return updated entity
     */
    public T update(T target, T updates) {
        var updated = mapper.patch(target, updates);
        return save(updated);
    }

    /**
     * Updates entity with given id with values from another entity
     * 
     * @param id id of entity to update
     * @param updates entity with desired changes
     * @return updated entity
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    @Override
    public T updateById(ID id, T updates) {
        var entity = getById(id);
        return update(entity, updates);
    }

    /**
     * Deletes entity with given id
     * 
     * @param id entity id
     * @throws ResourceNotFoundException if no entity with given id was found
     * @throws RelationExistsException if entity has relations with other entities
     */
    @Override
    public void deleteById(ID id) {
        var entity = getById(id);
        delete(entity);
    }

    /**
     * Deletes entity with given id, removing all existing relations
     * 
     * @param id entity id
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    @Override
    public void deleteByIdForce(ID id) {
        var entity = getById(id);
        entity.clearRelations();
        delete(entity);

        // id.pipe(this::getById)
        //     .peak(BaseEntity::clearRelations)
        //     .peak(this::delete);
    }
    
    /**
     * Deletes entity
     * @param entity entity to delete
     */
    protected void delete(T entity) {
        repository.delete(entity);
    }

    /**
     * Finds other entity with given id
     * 
     * @param id entity id
     * @return entity with given id
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    protected <K> Optional<K> getOtherById(Class<K> cls, ID id) {
        return Optional.ofNullable(
            entityManager.find(cls, id)
        );
    }

}
