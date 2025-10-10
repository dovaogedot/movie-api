package com.dovaogedot.kmdb.mapping.fetcher;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.dovaogedot.kmdb.repository.BaseRepository;

/**
 * Base class for fetching entities by their IDs.
 * 
 * @param <T> the type of entity to fetch
 */
public abstract class Fetcher<T> {

    @Autowired
    BaseRepository<T> repository;

    /**
     * Fetches entities by their IDs.
     * 
     * @param ids the IDs of the entities to fetch
     * @return a set of fetched entities
     */
    public Set<T> fetch(Set<Long> ids) {
        return ids.stream()
                .map(repository::findByIdOrThrow)
                .collect(Collectors.toSet());
    }

}