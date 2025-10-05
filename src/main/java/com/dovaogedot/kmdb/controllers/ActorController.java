package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.dto.ActorDTO;
import com.dovaogedot.kmdb.mapping.ActorMapper;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.services.ActorService;


/**
 * REST controller for {@link Actor} resource
 */
@RestController
@RequestMapping("/actors")
public class ActorController extends BaseController<Actor, Long, ActorDTO> {

    private final ActorService service;
    private final ActorMapper mapper;

    public ActorController(ActorService service, ActorMapper mapper) {
        super(service, mapper);
        this.service = service;
        this.mapper = mapper;
    }

    /**
     * GET /actors?name={name}
     */
    @GetMapping(params = "name")
    public List<ActorDTO> getByName(@RequestParam String name) {
        var actors = service.findAllByName(name).stream()
                .map(mapper::toDto)
                .toList();

        return actors;
    }

}
