package com.dovaogedot.kmdb.controllers.base;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.services.base.ActorService;

/**
 * REST controller for {@link Actor} resource
 */
@RestController
@RequestMapping("/actors")
public class ActorController extends BaseController<Actor, Long> {

    private final ActorService service;

    public ActorController(ActorService service) {
        super(service);
        this.service = service;
    }

    /**
     * GET /actors?name={name}
     */
    @GetMapping(params = "name")
    public Page<Actor> getByName(@RequestParam String name, Pageable page) {
        return service.findByName(name, page);
    }

    /**
     * Search actors by name
     */
    @GetMapping("/search")
    public Page<Actor> searchByName(@RequestParam String name, Pageable page) {
        return service.searchByName(name, page);
    }
}
