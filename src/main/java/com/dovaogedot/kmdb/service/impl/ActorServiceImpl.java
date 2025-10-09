package com.dovaogedot.kmdb.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dovaogedot.kmdb.dto.ActorDTO.ActorCreate;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorUpdate;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieGet;
import com.dovaogedot.kmdb.mapping.ActorMapper;
import com.dovaogedot.kmdb.mapping.MovieMapper;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.repository.ActorRepository;
import com.dovaogedot.kmdb.repository.MovieRepository;
import com.dovaogedot.kmdb.service.ActorService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ActorServiceImpl extends BaseServiceImpl<Actor, ActorCreate, ActorGet, ActorUpdate> implements ActorService {

    @Autowired private ActorRepository actorRepository;
    @Autowired private MovieRepository movieRepository;
    @Autowired private ActorMapper actorMapper;
    @Autowired private MovieMapper movieMapper;


    @Override
    protected Actor create(ActorCreate data) {
        return actorMapper.fromDto(data);
    }

    @Override
    protected ActorGet read(Actor data) {
        return actorMapper.toDto(data);
    }

    @Override
    protected Actor update(Actor actor, ActorUpdate updates) {
        return actorMapper.update(actor, updates);
    }

    @Override
    public Page<ActorGet> findByName(String name, Pageable pageable) {
        return actorRepository.findByNameIgnoreCase(name, pageable)
                .map(actorMapper::toDto);
    }

    @Override
    public Page<ActorGet> searchByName(String name, Pageable pageable) {
        return actorRepository.findByNameContainingIgnoreCase(name, pageable)
                .map(actorMapper::toDto);
    }

    @Override
    public Page<MovieGet> findMoviesByActorId(long id, Pageable pageable) {
        return movieRepository.findByActorsId(id, pageable)
                .map(movieMapper::toDto);
    }

}
