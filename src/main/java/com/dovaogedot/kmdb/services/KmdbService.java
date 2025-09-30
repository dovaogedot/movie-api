package com.dovaogedot.kmdb.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.repositories.KmdbRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import com.dovaogedot.kmdb.mapping.KmdbUpdater;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.model.KmdbEntity;


/**
 * Base service for managing entities in KMDB
 * 
 * @param <T> entity being managed
 * @param <Repository> repository of these entities
 * @param <Updater> updater used to update entities
 * 
 * @see KmdbEntity
 * @see KmdbRepository
 * @see KmdbUpdater
 */
@Service
public abstract class KmdbService<
        T extends KmdbEntity,
        Repository extends KmdbRepository<T>, 
        Updater extends KmdbUpdater<T>> {

    protected Repository repository;
    protected Updater updater;

    @PersistenceContext
    protected EntityManager entityManager;


    public KmdbService(Repository repository, Updater updater) {
        this.repository = repository;
        this.updater = updater;
    }

    /**
     * Saves new entity
     * 
     * @return created entity
     */
    public T create(T entity) {
        return repository.save(entity);
    }

    /**
     * Finds all entities
     * 
     * @return list of found entities
     */
    public List<T> getAll() {
        return repository.findAll();
    }

    /**
     * Finds entity with given id
     * 
     * @param id entity id
     * @return entity with given id
     * 
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    public T getById(long id) {
        return repository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }

    /**
     * Finds other entity with given id
     * 
     * @param id entity id
     * @return entity with given id
     * 
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    protected <K extends KmdbEntity> Optional<K> getOtherById(Class<K> cls, long id) {
        var k = entityManager.find(cls, id);

        return Optional.ofNullable(k);
    }

    /**
     * Updates entity with given id with values from another entity
     * 
     * @param id id of entity to update
     * @param updates entity with desired changes
     * @return updated entity
     * 
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    public T updateById(long id, T updates) {
        T entity = repository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);

        return update(entity, updates);
    }
    
    /**
     * Updates entity with values from another entity
     * 
     * @param id id of entity to update
     * @param updates entity with desired changes
     * @return updated entity
     * 
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    public T update(T entity, T updates) {
        updater.update(entity, updates);
        repository.save(entity);

        return entity;
    }

    /**
     * Deletes entity with given id
     * 
     * @param id entity id
     * 
     * @throws ResourceNotFoundException if no entity with given id was found
     */
    public void deleteById(long id) {
        repository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
        
        repository.deleteById(id);
    }
    
}
