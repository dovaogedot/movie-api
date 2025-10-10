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
 * <p>
 * Provides following methods:
 * <ul>
 * <li>/post - creates a new entity
 * <li>/get - retrieves a page of entities
 * <li>/get/{id} - retrieves an entity by id
 * <li>/patch/{id} - updates an existing entity
 * <li>/delete/{id} - deletes an existing entity
 * </ul>
 * 
 * @param <TPost>  the type of the request body for POST method
 * @param <TGet>   the type of the response body for GET method
 * @param <TPatch> the type of the request body for PATCH method
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public abstract class BaseController<TPost, TGet, TPatch> {

    private final BaseService<TPost, TGet, TPatch> service;

    /**
     * Creates an entity.
     *
     * @param entity the entity to create
     * @return location of the new resource
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TGet post(@RequestBody @Valid TPost entity) {
        return service.save(entity);
    }

    /**
     * Retrieves all entities.
     * 
     * @return paginated list of entities
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<TGet> get(Pageable pageable) {
        return service.findAll(pageable);
    }

    /**
     * Retrieves an entity by its ID.
     * 
     * @param id the ID of the entity
     * @return the entity with the specified ID
     */
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TGet getById(@PathVariable long id) {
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
    public TGet patch(
            @PathVariable long id,
            @RequestBody @Valid TPatch entity) {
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
