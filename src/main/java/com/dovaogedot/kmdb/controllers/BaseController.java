package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.dovaogedot.kmdb.dto.groups.Patch;
import com.dovaogedot.kmdb.dto.groups.Post;
import com.dovaogedot.kmdb.mapping.BaseMapper;
import com.dovaogedot.kmdb.model.BaseEntity;
import com.dovaogedot.kmdb.services.BaseService;

import jakarta.validation.groups.Default;
import lombok.RequiredArgsConstructor;


/**
 * Basic REST conroller for api calls to manage KMDB.
 */
@RestController
@RequiredArgsConstructor
public abstract class BaseController<T extends BaseEntity<ID>, ID, Dto> {

    private final BaseService<T, ID, Dto> service;
    private final BaseMapper<T, Dto> mapper;

    /**
     * POST /[entity]
     */
    @PostMapping
    public ResponseEntity<Void> post(@RequestBody @Validated(value = Post.class) Dto dto) {
        var entity = mapper.fromDto(dto);
        var saved = service.save(entity);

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
    public List<Dto> get() {
        var entities = service.getAll().stream()
                .map(mapper::toDto)
                .toList();

        return entities;
    }

    /**
     * GET /[entity]/{id}
     */
    @GetMapping("/{id}")
    public Dto get(@PathVariable ID id) {
        var entity = service.getById(id);
        Dto dto = mapper.toDto(entity);

        return dto;
    }

    /**
     * PATCH /[entity]/{id}
     */
    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void patch(@PathVariable ID id, @RequestBody @Validated(value = {Default.class, Patch.class}) Dto entityUpdates) {
        service.updateById(id, entityUpdates);
    }

    /**
     * DELETE /[entity]/{id}?force={force:false}
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable ID id,
            @RequestParam(defaultValue = "false") boolean force) {

        if (force) {
            service.deleteByIdForced(id);
        } else {
            service.deleteById(id);
        }
    }
    
}
