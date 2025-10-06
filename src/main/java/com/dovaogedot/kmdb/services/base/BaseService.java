package com.dovaogedot.kmdb.services.base;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface BaseService<T, ID> {
    Page<T> getAll(Pageable page);
    T getById(ID id);
    T save(T entity);
    T updateById(ID id, T entity);
    void deleteById(ID id);
    void deleteByIdForce(ID id);
}
