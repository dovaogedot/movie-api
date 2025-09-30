package com.dovaogedot.kmdb.mapping;


/**
 * Converts 'request body -> entity' and 'entity -> response body'
 */
public interface KmdbConverter<T, Payload, Projection> {

    /**
     * Converts request body to entity
     * @param payload request body
     * @return entity
     */
    T toEntity(Payload payload);

    /**
     * Converts entity to response body
     * @param entity entity
     * @return response body
     */
    Projection toProjection(T entity);
    
}
