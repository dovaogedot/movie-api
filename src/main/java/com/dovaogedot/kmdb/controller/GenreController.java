package com.dovaogedot.kmdb.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreUpdate;
import com.dovaogedot.kmdb.service.GenreService;

/**
 * REST controller for {@link Gerne} resource
 */
@RestController
@RequestMapping("/api/genres")
public class GenreController extends BaseController<GenreCreate, GenreGet, GenreUpdate> {

    private final GenreService genreService;

    public GenreController(GenreService service) {
        super(service);
        this.genreService = service;
    }

    @GetMapping(params = "name")
    public GenreGet getByName(@RequestParam String name) {
        return genreService.findByName(name);
    }

}
