package com.dovaogedot.kmdb.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieCreate;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieUpdate;
import com.dovaogedot.kmdb.mapping.impl.ActorMapperImpl;
import com.dovaogedot.kmdb.mapping.impl.MovieMapperImpl;
import com.dovaogedot.kmdb.model.Movie;
import com.dovaogedot.kmdb.repository.ActorRepository;
import com.dovaogedot.kmdb.repository.MovieRepository;
import com.dovaogedot.kmdb.service.MovieService;

import jakarta.transaction.Transactional;

/**
 * Implementation of {@link MovieService} interface.
 */
@Service
@Transactional
public class MovieServiceImpl extends BaseServiceImpl<Movie, MovieCreate, MovieGet, MovieUpdate>
        implements MovieService {

    @Autowired
    private MovieRepository movieRepository;
    @Autowired
    private ActorRepository actorRepository;
    @Autowired
    private MovieMapperImpl movieMapper;
    @Autowired
    private ActorMapperImpl actorMapper;

    @Override
    protected Movie update(Movie movie, MovieUpdate updates) {
        return movieMapper.update(movie, updates);
    }

    @Override
    protected Movie fromDto(MovieCreate data) {
        return movieMapper.fromDto(data);
    }

    @Override
    protected MovieGet toDto(Movie data) {
        return movieMapper.toDto(data);
    }

    @Override
    public Page<MovieGet> findByGenresId(long id, Pageable pageable) {
        return movieRepository.findByGenresId(id, pageable)
                .map(this::toDto);
    }

    @Override
    public Page<MovieGet> findByActorsId(long id, Pageable pageable) {
        return movieRepository.findByActorsId(id, pageable)
                .map(this::toDto);
    }

    @Override
    public Page<MovieGet> findByReleaseYear(int year, Pageable pageable) {
        return movieRepository.findByReleaseYear(year, pageable)
                .map(this::toDto);
    }

    @Override
    public Page<ActorGet> findActorsByMoviesId(long id, Pageable pageable) {
        return actorRepository.findActorsByMoviesId(id, pageable)
                .map(actorMapper::toDto);
    }

    @Override
    public Page<MovieGet> searchByTitle(String title, Pageable pageable) {
        return movieRepository.findByTitleContainingIgnoreCase(title, pageable)
                .map(this::toDto);
    }

}
