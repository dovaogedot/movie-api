package com.dovaogedot.kmdb.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.services.GenreService;


/**
 * REST controller for {@link Gerne} resource
 */
@RestController
@RequestMapping("/genres")
public class GenreController extends BaseController<Genre, Long> {

    public GenreController(GenreService service) {
        super(service);
    }
    
}
