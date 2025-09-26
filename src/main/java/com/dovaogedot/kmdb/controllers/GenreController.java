package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.dovaogedot.kmdb.data.Genre;
import com.dovaogedot.kmdb.dto.GenreDto;
import com.dovaogedot.kmdb.exceptions.ConflictingResourceException;
import com.dovaogedot.kmdb.exceptions.DeletionOfExistingRelationshipException;
import com.dovaogedot.kmdb.exceptions.ResourceNotFoundException;
import com.dovaogedot.kmdb.services.GenreService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/genres")
public class GenreController {

    @Autowired
    private GenreService genreService;

    /**
     * POST /genres
     * @throws ConflictingResourceException 
     */
    @PostMapping
    public ResponseEntity<Void> postGenre(@RequestBody @Valid GenreDto genreDto) throws ConflictingResourceException {
        var savedGenre = genreService.createGenre(genreDto.name);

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
    public ResponseEntity<List<Genre>> getGenres() {
        return ResponseEntity.ok(genreService.getAllGenres());
    }

    /**
     * GET /genres/{id}
     * @throws ResourceNotFoundException 
     */
    @GetMapping(path = "/{id}")
    public ResponseEntity<Genre> getGenre(@PathVariable long id) throws ResourceNotFoundException {
        return ResponseEntity.ok(genreService.getGenreById(id));
    }

    /**
     * PATCH /genres/{id}
     * @throws ResourceNotFoundException 
     * @throws ConflictingResourceException 
     */
    @PatchMapping(path = "/{id}")
    public ResponseEntity<Genre> patchGenre(
            @PathVariable long id,
            @RequestBody GenreDto genreUpdates) throws ResourceNotFoundException, ConflictingResourceException {

        genreService.updateGenre(id, genreUpdates);
        return ResponseEntity.noContent().build();
    }

    /**
     * DELETE /genres/{id}
     * @throws ResourceNotFoundException 
     * @throws DeletionOfExistingRelationshipException 
     */
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable long id) 
            throws ResourceNotFoundException, DeletionOfExistingRelationshipException {
                
        genreService.deleteGenre(id);
        return ResponseEntity.noContent().build();
    }
}
