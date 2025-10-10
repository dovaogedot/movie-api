package com.dovaogedot.kmdb.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import com.dovaogedot.kmdb.model.BaseEntity;
import com.dovaogedot.kmdb.repository.BaseRepository;
import com.dovaogedot.kmdb.service.BaseService;

/**
 * Base service implementation for CRUD operations.
 *
 * @param <T>       the type of the entity
 * @param <TCreate> the type of the create DTO
 * @param <TGet>    the type of the read DTO
 * @param <TUpdate> the type of the update DTO
 */
@Service
@Transactional
public abstract class BaseServiceImpl<T extends BaseEntity, TCreate, TGet, TUpdate>
        implements BaseService<TCreate, TGet, TUpdate> {

    @Autowired
    private BaseRepository<T> repository;

    @PersistenceContext
    protected EntityManager entityManager;

    /**
     * Maps DTO to Entity.
     * 
     * @param data DTO to map
     * @return entity mapped from DTO
     */
    protected abstract T fromDto(TCreate data);

    /**
     * Maps Entity to DTO.
     * 
     * @param data entity to map
     * @return DTO mapped from entity
     */
    protected abstract TGet toDto(T data);

    /**
     * Updates entity with values from another entity. Does not save entity to
     * database.
     * 
     * @param target  entity to update
     * @param updates entity with desired changes
     * @return updated entity
     */
    protected abstract T update(T target, TUpdate updates);

    @Override
    public TGet save(TCreate data) {
        var entity = fromDto(data);
        var saved = repository.save(entity);
        TGet dto = toDto(saved);
        return dto;
    }

    @Override
    public Page<TGet> saveAll(List<TCreate> data) {
        var entities = data.stream()
                .map(this::fromDto)
                .toList();
        var saved = repository.saveAll(entities);
        var dtos = new PageImpl<>(saved)
                .map(this::toDto);
        return dtos;
    }

    @Override
    public Page<TGet> findAll(Pageable pageable) {
        var page = repository.findAll(pageable);
        var dtos = page.map(this::toDto);
        return dtos;
    }

    @Override
    public TGet findById(long id) {
        var entity = repository.findByIdOrThrow(id);
        TGet dto = toDto(entity);
        return dto;
    }

    @Override
    public TGet updateById(long id, TUpdate updatesData) {
        var target = repository.findByIdOrThrow(id);
        var updated = update(target, updatesData);
        var saved = repository.save(updated);
        TGet dto = toDto(saved);
        return dto;
    }

    @Override
    public void deleteById(long id) {
        var entity = repository.findByIdOrThrow(id);
        repository.delete(entity);
    }

    @Override
    public void deleteByIdForce(long id) {
        var entity = repository.findByIdOrThrow(id);
        entity.clearRelations();
        repository.delete(entity);
    }

}
