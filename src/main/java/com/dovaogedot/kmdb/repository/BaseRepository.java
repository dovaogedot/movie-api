package com.dovaogedot.kmdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import com.dovaogedot.kmdb.exception.ResourceNotFoundException;

/**
 * Base CRUD repository for KMDB.
 */
@NoRepositoryBean
public interface BaseRepository<T> extends JpaRepository<T, Long> {
    default String getResourceName() {
        return "Resource";
    }

    default T findByIdOrThrow(long id) {
        return findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(getResourceName() + " not found with id: " + id));
    }
}
