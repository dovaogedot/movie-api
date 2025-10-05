package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.services.ActorService;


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
    public List<Actor> getByName(@RequestParam String name) {
        return service.findAllByName(name);
    }

}
