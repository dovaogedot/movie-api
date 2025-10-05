package com.dovaogedot.kmdb.services;

import java.util.List;


public interface BaseService<T, ID> {
    List<T> getAll();
    T getById(ID id);
    T save(T entity);
    T updateById(ID id, T entity);
    void deleteById(ID id);
    void deleteByIdForced(ID id);
}
