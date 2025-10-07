package com.dovaogedot.kmdb.controllers.base;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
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
     * Retrieve actor with given name.
     * 
     * @param name actor's name
     * @return actor with given name
     */
    @GetMapping(params = "name")
    @ResponseStatus(HttpStatus.OK)
    public Page<Actor> getByName(@RequestParam String name, Pageable page) {
        return service.findByName(name, page);
    }

    /**
     * Search actors by name that contains given string, case insensitive.
     * 
     * @param name actor's name
     * @return actors that contains given string in their names
     */
    @GetMapping("/search")
    @ResponseStatus(HttpStatus.OK)
    public Page<Actor> searchByName(@RequestParam String name, Pageable page) {
        return service.searchByName(name, page);
    }
}
