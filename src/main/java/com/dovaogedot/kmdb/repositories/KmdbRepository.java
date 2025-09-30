package com.dovaogedot.kmdb.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.model.KmdbEntity;

/**
 * Base CRUD repository for KMDB
 */
@NoRepositoryBean
public interface KmdbRepository<T extends KmdbEntity> extends JpaRepository<T, Long> {

    /**
     * Unlike {@link JpaRepository#findAllById}, throws {@link ResourceNotFoundException} 
     * if no resource found for any id in the list.
     * 
     * @param ids list of ids
     * @return list of resources
     */
    default List<T> findAllById(List<Long> ids) {
        return ids.stream()
                .map(this::findById)
                .map(o -> o.orElseThrow(ResourceNotFoundException::new))
                .toList();
    }

}
