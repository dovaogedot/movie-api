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
     * POST /[entity]
     */
    @PostMapping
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
     * GET /[entity]?page={page}&size={size}&sort={sort}
     */
    @GetMapping
    public Page<T> get(Pageable page) {
        return service.getAll(page);
    }

    /**
     * GET /[entity]/{id}
     */
    @GetMapping("/{id}")
    public T get(@PathVariable ID id) {
        return service.getById(id);
    }

    /**
     * PATCH /[entity]/{id}
     */
    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void patch(@PathVariable ID id, @RequestBody @Validated(value = {Default.class, Patch.class}) T entity) {
        service.updateById(id, entity);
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
            service.deleteByIdForce(id);
        } else {
            service.deleteById(id);
        }
    }
    
}
