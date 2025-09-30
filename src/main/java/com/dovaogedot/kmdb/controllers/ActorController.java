package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.mapping.ActorMapper;
import com.dovaogedot.kmdb.dto.ActorPayload;
import com.dovaogedot.kmdb.dto.ActorProjection;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.services.ActorService;


/**
 * REST controller for {@link Actor} resource
 */
@RestController
@RequestMapping("/actors")
public class ActorController extends KmdbController<
        Actor, ActorPayload, ActorProjection,
        ActorService, ActorMapper> {

    @Autowired
    public ActorController(ActorService service, ActorMapper mapper) {
        super(service, mapper);
    }


    /**
     * GET /actors?name={name}
     */
    @GetMapping(params = "name")
    public ResponseEntity<List<ActorProjection>> getByName(@RequestParam String name) {
        var actors = service.findAllByName(name).stream()
                .map(mapper::toProjection)
                .toList();

        return ResponseEntity.ok(actors);
    }

}
