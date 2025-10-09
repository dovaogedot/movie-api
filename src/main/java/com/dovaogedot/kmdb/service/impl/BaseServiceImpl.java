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

@Service
@Transactional
public abstract class BaseServiceImpl<T extends BaseEntity, CreateT, ReadT, UpdateT>
        implements BaseService<CreateT, ReadT, UpdateT> {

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
    protected abstract T create(CreateT data);

    /**
     * Maps Entity to DTO.
     * 
     * @param data entity to map
     * @return DTO mapped from entity
     */
    protected abstract ReadT read(T data);

    /**
     * Updates entity with values from another entity. Does not save entity to
     * database.
     * 
     * @param target  entity to update
     * @param updates entity with desired changes
     * @return updated entity
     */
    protected abstract T update(T target, UpdateT updates);

    @Override
    public ReadT save(CreateT data) {
        var entity = create(data);
        var saved = repository.save(entity);
        ReadT dto = read(saved);
        return dto;
    }

    @Override
    public Page<ReadT> saveAll(List<CreateT> data) {
        var entities = data.stream()
                .map(this::create)
                .toList();
        var saved = repository.saveAll(entities);
        var dtos = new PageImpl<>(saved)
                .map(this::read);
        return dtos;
    }

    @Override
    public Page<ReadT> findAll(Pageable pageable) {
        var page = repository.findAll(pageable);
        var dtos = page.map(this::read);
        return dtos;
    }

    @Override
    public ReadT findById(long id) {
        var entity = repository.findByIdOrThrow(id);
        ReadT dto = read(entity);
        return dto;
    }

    @Override
    public ReadT updateById(long id, UpdateT updatesData) {
        var target = repository.findByIdOrThrow(id);
        var updated = update(target, updatesData);
        var saved = repository.save(updated);
        ReadT dto = read(saved);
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
