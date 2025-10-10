package com.dovaogedot.kmdb.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreUpdate;
import com.dovaogedot.kmdb.mapping.impl.GenreMapperImpl;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.service.GenreService;

import jakarta.transaction.Transactional;

/**
 * Implementation of the {@link GenreService} interface.
 */
@Service
@Transactional
public class GenreServiceImpl extends BaseServiceImpl<Genre, GenreCreate, GenreGet, GenreUpdate>
        implements GenreService {

    @Autowired
    private GenreMapperImpl genreMapper;

    @Override
    protected Genre fromDto(GenreCreate data) {
        return genreMapper.fromDto(data);
    }

    @Override
    protected GenreGet toDto(Genre data) {
        return genreMapper.toDto(data);
    }

    @Override
    protected Genre update(Genre genre, GenreUpdate updates) {
        return genreMapper.update(genre, updates);
    }

}
