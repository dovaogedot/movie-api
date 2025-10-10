package com.dovaogedot.kmdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import com.dovaogedot.kmdb.exception.ResourceNotFoundException;

/**
 * Base CRUD repository for KMDB.
 */
@NoRepositoryBean
public interface BaseRepository<T> extends JpaRepository<T, Long> {

    /**
     * @return name of the managed resource.
     */
    default String getResourceName() {
        return "Resource";
    }

    /**
     * Find entity by ID or throw exception if not found.
     * 
     * @param id entity id
     * @return entity
     * @throws ResourceNotFoundException if entity was not found
     */
    default T findByIdOrThrow(long id) {
        return findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(getResourceName() + " not found with id: " + id));
    }
    
}
