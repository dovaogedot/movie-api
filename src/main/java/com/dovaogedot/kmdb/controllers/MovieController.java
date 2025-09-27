package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.dovaogedot.kmdb.dto.MovieMapper;
import com.dovaogedot.kmdb.dto.MoviePayload;
import com.dovaogedot.kmdb.dto.MovieProjection;
import com.dovaogedot.kmdb.services.MovieService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/movies")
public class MovieController {

    @Autowired
    private MovieService movieService;

    /**
     * POST /movies
     */
    @PostMapping
    public ResponseEntity<Void> postGenre(@RequestBody @Valid MoviePayload movieDto) {
        var movie = MovieMapper.INSTANCE.toEntity(movieDto);
        var saved = movieService.createMovie(movie);

        var location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    /**
     * GET /movies
     */
    @GetMapping
    public ResponseEntity<List<MovieProjection>> getGenres() {
        var movies = movieService.getAllMovies().stream()
                .map(MovieMapper.INSTANCE::toProjection)
                .toList();

        return ResponseEntity.ok(movies);
    }

    /**
     * GET /movies/{id}
     */
    @GetMapping(path = "/{id}")
    public ResponseEntity<MovieProjection> getGenre(@PathVariable long id) {
        var movie = movieService.getMovieById(id);
        var proj = MovieMapper.INSTANCE.toProjection(movie);

        return ResponseEntity.ok(proj);
    }

    /**
     * PATCH /movies/{id}
     */
    @PatchMapping(path = "/{id}")
    public ResponseEntity<Void> patchGenre(@PathVariable long id, @RequestBody MoviePayload movieUpdates) {
        var updates = MovieMapper.INSTANCE.toEntity(movieUpdates);
        movieService.updateMovie(id, updates);

        return ResponseEntity.noContent().build();
    }

    /**
     * DELETE /movies/{id}
     */
    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteGenre(@PathVariable long id) {
        movieService.deleteMovie(id);

        return ResponseEntity.noContent().build();
    }
}
