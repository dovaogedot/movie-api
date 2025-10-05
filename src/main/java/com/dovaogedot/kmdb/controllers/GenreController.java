package com.dovaogedot.kmdb.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.dto.GenreDTO;
import com.dovaogedot.kmdb.mapping.GenreMapper;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.services.GenreService;


/**
 * REST controller for {@link Gerne} resource
 */
@RestController
@RequestMapping("/genres")
public class GenreController extends BaseController<Genre, Long, GenreDTO> {

    public GenreController(GenreService service, GenreMapper mapper) {
        super(service, mapper);
    }
    
}
