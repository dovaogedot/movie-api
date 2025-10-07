package com.dovaogedot.kmdb.controllers.base;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
import com.dovaogedot.kmdb.model.BaseEntity;
import com.dovaogedot.kmdb.services.base.BaseService;

import jakarta.validation.groups.Default;

/**
 * Basic REST conroller for api calls to manage KMDB.
 */
@RestController
public abstract class BaseController<T extends BaseEntity<ID>, ID> {

    private final BaseService<T, ID> service;

    public BaseController(BaseService<T, ID> service) {
        this.service = service;
    }

    /**
     * Creates an entity.
     *
     * @param entity the entity to create
     * @return location of the new resource
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Void> post(@RequestBody @Validated(value = Post.class) T entity) {
        var saved = service.save(entity);

        var location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    /**
     * Retrieves all entities.
     * 
     * @return paginated list of entities
     */
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<T> get(Pageable page) {
        return service.getAll(page);
    }

    /**
     * Retrieves an entity by its ID.
     * 
     * @param id the ID of the entity
     * @return the entity
     */
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public T get(@PathVariable ID id) {
        return service.getById(id);
    }

    /**
     * Applies partial updates to an entity.
     * 
     * @param id     the ID of the entity
     * @param entity entity with fields that need to be updated
     */
    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void patch(
            @PathVariable ID id,
            @RequestBody @Validated(value = { Default.class, Patch.class }) T entity) {
        service.updateById(id, entity);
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
            @PathVariable ID id,
            @RequestParam(defaultValue = "false") boolean force) {

        if (force) {
            service.deleteByIdForce(id);
        } else {
            service.deleteById(id);
        }
    }

}
