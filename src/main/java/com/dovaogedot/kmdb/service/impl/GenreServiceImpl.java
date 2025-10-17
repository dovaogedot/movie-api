package com.dovaogedot.kmdb.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreUpdate;
import com.dovaogedot.kmdb.exception.ResourceNotFoundException;
import com.dovaogedot.kmdb.mapping.impl.GenreMapperImpl;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.repository.GenreRepository;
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
    private GenreRepository genrereRepository;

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

    @Override
    public GenreGet findByName(String name) {
        return genrereRepository.findByNameIgnoreCase(name)
                .map(genreMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Could not find genre with name '" + name + "'"));
    }

}
