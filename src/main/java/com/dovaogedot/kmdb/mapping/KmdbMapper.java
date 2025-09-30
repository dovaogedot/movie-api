package com.dovaogedot.kmdb.mapping;


/**
 * Combines {@link KmdbConverter} and {@link KmdbUpdater}
 */
public interface KmdbMapper<T, Payload, Projection> extends 
        KmdbConverter<T, Payload, Projection>,
        KmdbUpdater<T> {}
