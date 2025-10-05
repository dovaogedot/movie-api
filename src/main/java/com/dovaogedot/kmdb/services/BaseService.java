package com.dovaogedot.kmdb.services;

import java.util.List;


public interface BaseService<T, ID, Dto> {
    List<T> getAll();
    T getById(ID id);
    T save(T entity);
    T updateById(ID id, Dto entity);
    void deleteById(ID id);
    void deleteByIdForced(ID id);
}
