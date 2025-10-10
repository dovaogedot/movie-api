package com.dovaogedot.kmdb.mapping;

import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreUpdate;
import com.dovaogedot.kmdb.model.Genre;

/**
 * Mapper of {@link Genre} entities.
 */
public interface GenreMapper extends BaseMapper<Genre, GenreCreate, GenreGet, GenreUpdate> {
}
