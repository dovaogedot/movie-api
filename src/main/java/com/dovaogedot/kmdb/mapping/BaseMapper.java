package com.dovaogedot.kmdb.mapping;


public interface BaseMapper<T, Dto> {
    T fromDto(Dto payload);
    Dto toDto(T entity);
    T patch(T target, Dto source);
}