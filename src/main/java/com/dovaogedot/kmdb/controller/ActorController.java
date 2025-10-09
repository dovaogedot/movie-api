package com.dovaogedot.kmdb.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.dto.ActorDTO.ActorCreate;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorUpdate;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.service.ActorService;

/**
 * REST controller for {@link Actor} resource
 */
@RestController
@RequestMapping("/api/actors")
public class ActorController extends BaseController<ActorCreate, ActorGet, ActorUpdate> {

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
    public Page<ActorGet> getByName(@RequestParam String name, Pageable pageable) {
        return service.findByName(name, pageable);
    }

    /**
     * Search actors by name that contains given string, case insensitive.
     * 
     * @param name actor's name
     * @return actors that contains given string in their names
     */
    @GetMapping("/search")
    @ResponseStatus(HttpStatus.OK)
    public Page<ActorGet> searchByName(@RequestParam String name, Pageable pageable) {
        return service.searchByName(name, pageable);
    }

}
