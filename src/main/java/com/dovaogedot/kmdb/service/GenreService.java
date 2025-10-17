package com.dovaogedot.kmdb.service;

import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreUpdate;
import com.dovaogedot.kmdb.model.Genre;

/**
 * Service for managing {@link Genre} entities.
 */
public interface GenreService extends BaseService<GenreCreate, GenreGet, GenreUpdate> {

    /**
     * Finds all genres with given name.
     * 
     * @param name genre's name
     * @return page of genres
     */
    GenreGet findByName(String name);

}
