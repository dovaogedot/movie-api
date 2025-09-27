package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.dovaogedot.kmdb.dto.GenreMapper;
import com.dovaogedot.kmdb.dto.GenrePayload;
import com.dovaogedot.kmdb.dto.GenreProjection;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.services.GenreService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/genres")
public class GenreController {

    @Autowired
    private GenreService genreService;

    /**
     * POST /genres
     */
    @PostMapping
    public ResponseEntity<Void> postGenre(@RequestBody @Valid GenrePayload genreDto) {
        var genre = GenreMapper.INSTANCE.toEntity(genreDto);
        var savedGenre = genreService.createGenre(genre);

        var location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedGenre.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    /**
     * GET /genres
     */
    @GetMapping
    public ResponseEntity<List<GenreProjection>> getGenres() {
        var genres = genreService.getAllGenres().stream()
                .map(GenreMapper.INSTANCE::toProjection)
                .toList();

        return ResponseEntity.ok(genres);
    }

    /**
     * GET /genres/{id}
     */
    @GetMapping(path = "/{id}")
    public ResponseEntity<GenreProjection> getGenre(@PathVariable long id) {
        var genre = genreService.getGenreById(id);
        var proj = GenreMapper.INSTANCE.toProjection(genre);

        return ResponseEntity.ok(proj);
    }

    /**
     * PATCH /genres/{id}
     */
    @PatchMapping(path = "/{id}")
    public ResponseEntity<Genre> patchGenre(@PathVariable long id, @RequestBody GenrePayload genreUpdates) {
        var updates = GenreMapper.INSTANCE.toEntity(genreUpdates);
        genreService.updateGenre(id, updates);

        return ResponseEntity.noContent().build();
    }

    /**
     * DELETE /genres/{id}
     */
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable long id) {
        genreService.deleteGenre(id);
                
        return ResponseEntity.noContent().build();
    }
}
