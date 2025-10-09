package com.dovaogedot.kmdb.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreUpdate;
import com.dovaogedot.kmdb.mapping.GenreMapper;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.service.GenreService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class GenreServiceImpl extends BaseServiceImpl<Genre, GenreCreate, GenreGet, GenreUpdate> implements GenreService {

    @Autowired private GenreMapper genreMapper;

    @Override
    protected Genre create(GenreCreate data) {
        return genreMapper.fromDto(data);
    }

    @Override
    protected GenreGet read(Genre data) {
        return genreMapper.toDto(data);
    }

    @Override
    protected Genre update(Genre genre, GenreUpdate updates) {
        return genreMapper.update(genre, updates);
    }

}
