package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.dovaogedot.kmdb.mapping.KmdbMapper;
import com.dovaogedot.kmdb.mapping.KmdbUpdater;
import com.dovaogedot.kmdb.model.KmdbEntity;
import com.dovaogedot.kmdb.repositories.KmdbRepository;
import com.dovaogedot.kmdb.services.KmdbService;

import jakarta.validation.Valid;


/**
 * Basic REST conroller for api calls to manage KMDB.
 * 
 * @param <T> entity managed by this controller
 * @param <Payload> view of entity used in request body of POST and PATCH
 * @param <Projection> view of entity used in response body of GET
 * @param <Service> service to use for this entity
 * @param <Mapper> mapper to map 'request -> entity' and 'entity -> response'
 * 
 */
@RestController
public abstract class KmdbController<
        T extends KmdbEntity,
        Payload,
        Projection,
        Service extends KmdbService<
            T,
            ? extends KmdbRepository<T>,
            ? extends KmdbUpdater<T>>,
        Mapper extends KmdbMapper<T, Payload, Projection>> {

    protected Service service;
    protected Mapper mapper;


    @Autowired
    public KmdbController(Service service, Mapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }
    
    /**
     * POST /[entity]
     */
    @PostMapping
    public ResponseEntity<Void> post(@RequestBody @Valid Payload dto) {
        T entity = mapper.toEntity(dto);
        T saved = service.create(entity);

        var location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    /**
     * GET /[entity]
     */
    @GetMapping
    public ResponseEntity<List<Projection>> get() {
        var entities = service.getAll().stream()
                .map(mapper::toProjection)
                .toList();

        return ResponseEntity.ok(entities);
    }

    /**
     * GET /[entity]/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Projection> get(@PathVariable long id) {
        T entity = service.getById(id);
        var projection = mapper.toProjection(entity);

        return ResponseEntity.ok(projection);
    }

    /**
     * PATCH /[entity]/{id}
     */
    @PatchMapping("/{id}")
    public ResponseEntity<Void> patch(@PathVariable long id, @RequestBody Payload entityUpdates) {
        T updates = mapper.toEntity(entityUpdates);
        service.updateById(id, updates);

        return ResponseEntity.noContent().build();
    }

    /**
     * DELETE /[entity]/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
    
}
