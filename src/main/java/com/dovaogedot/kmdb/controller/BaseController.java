package com.dovaogedot.kmdb.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.service.BaseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Basic REST conroller for api calls to manage KMDB.
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public abstract class BaseController<CreateT, ReadT, UpdateT> {

    private final BaseService<CreateT, ReadT, UpdateT> service;

    /**
     * Creates an entity.
     *
     * @param entity the entity to create
     * @return location of the new resource
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReadT post(@RequestBody @Valid CreateT entity) {
        return service.save(entity);
    }

    /**
     * Retrieves all entities.
     * 
     * @return paginated list of entities
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ReadT> get(Pageable pageable) {
        return service.findAll(pageable);
    }

    /**
     * Retrieves an entity by its ID.
     * 
     * @param id the ID of the entity
     * @return the entity
     */
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ReadT get(@PathVariable long id) {
        return service.findById(id);
    }

    /**
     * Applies partial updates to an entity.
     * 
     * @param id     the ID of the entity
     * @param entity entity with fields that need to be updated
     * @return updated entity
     */
    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ReadT patch(
            @PathVariable long id,
            @RequestBody @Valid UpdateT entity) {
        return service.updateById(id, entity);
    }

    /**
     * Deletes an entity by its ID. Does not delete if the entity has any
     * associations with other entities, unless <code>force=true</code> is passed.
     * 
     * @param id    the ID of the entity
     * @param force whether to ignore associations or not
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable long id,
            @RequestParam(defaultValue = "false") boolean force) {

        if (force) {
            service.deleteByIdForce(id);
        } else {
            service.deleteById(id);
        }
    }

}
