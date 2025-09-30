package com.dovaogedot.kmdb.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.mapping.GenreMapper;
import com.dovaogedot.kmdb.dto.GenrePayload;
import com.dovaogedot.kmdb.dto.GenreProjection;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.services.GenreService;


/**
 * REST controller for {@link Gerne} resource
 */
@RestController
@RequestMapping("/genres")
public class GenreController extends KmdbController<
        Genre, GenrePayload, GenreProjection,
        GenreService, GenreMapper> {

    @Autowired
    public GenreController(GenreService service, GenreMapper mapper) {
        super(service, mapper);
    }
    
}
