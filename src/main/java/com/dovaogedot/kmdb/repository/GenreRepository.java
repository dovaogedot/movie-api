package com.dovaogedot.kmdb.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.model.Genre;

/**
 * CRUD repository for {@link Genre} entity.
 */
@Repository
public interface GenreRepository extends BaseRepository<Genre> {
    
    @Override
    default String getResourceName() {
        return "Genre";
    }

    /**
     * Finds genre with given name.
     * 
     * @param name genre's name
     * @return maybe genre
     */
    public Optional<Genre> findByNameIgnoreCase(String name);

}
