package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.mapping.ActorMapper;
import com.dovaogedot.kmdb.mapping.GenreMapper;
import com.dovaogedot.kmdb.mapping.MovieMapper;
import com.dovaogedot.kmdb.dto.ActorProjection;
import com.dovaogedot.kmdb.dto.GenreProjection;
import com.dovaogedot.kmdb.dto.MoviePayload;
import com.dovaogedot.kmdb.dto.MovieProjection;
import com.dovaogedot.kmdb.model.Movie;
import com.dovaogedot.kmdb.services.MovieService;


/**
 * REST controller for {@link Movie} resource
 */
@RestController
@RequestMapping("/movies")
public class MovieController extends KmdbController<
        Movie, MoviePayload, MovieProjection,
        MovieService, MovieMapper> {

    @Autowired
    public MovieController(MovieService service, MovieMapper mapper) {
        super(service, mapper);
    }

    /**
     * POST /movies/{id}/genres
     */
    @PostMapping("/{id}/genres")
    public ResponseEntity<Void> addGenre(@PathVariable long id, @RequestBody List<Long> genreIds) {
        service.addGenres(id, genreIds);

        return ResponseEntity.ok().build();
    }

    /**
     * GET /movies/{id}/genres
     */
    @GetMapping("/{id}/genres")
    public ResponseEntity<List<GenreProjection>> getGenres(@PathVariable long id) {
        var genres = service.getById(id).getGenres().stream()
                .map(GenreMapper.INSTANCE::toProjection)
                .toList();

        return ResponseEntity.ok(genres);
    }

    /**
     * DELETE /movies/{id}/genres/{genreId}
     */
    @DeleteMapping("/{id}/genres/{genreId}")
    public ResponseEntity<Void> deleteGenre(@PathVariable long id, @PathVariable long genreId) {
        service.deleteGenre(id, genreId);

        return ResponseEntity.noContent().build();
    }

    /**
     * POST /movies/{id}/actors
     */
    @PostMapping("/{id}/actors")
    public ResponseEntity<Void> addActor(@PathVariable long id, @RequestBody List<Long> actorIds) {
        service.addActors(id, actorIds);

        return ResponseEntity.ok().build();
    }

    /**
     * GET /movies/{id}/actors
     */
    @GetMapping("/{id}/actors")
    public ResponseEntity<List<ActorProjection>> getActors(@PathVariable long id) {
        var actors = service.getById(id).getActors().stream()
                .map(ActorMapper.INSTANCE::toProjection)
                .toList();

        return ResponseEntity.ok(actors);
    }

    /**
     * DELETE /movies/{id}/actors/{actorId}
     */
    @DeleteMapping("/{id}/actors/{actorId}")
    public ResponseEntity<Void> deleteActor(@PathVariable long id, @PathVariable long actorId) {
        service.deleteActor(id, actorId);

        return ResponseEntity.noContent().build();
    }

    /**
     * GET /movies?genreId={genreId}
     */
    @GetMapping(params = "genreId")
    public ResponseEntity<List<MovieProjection>> getByGenre(@RequestParam Long genreId) {
        var movies = service.getByGenreId(genreId).stream()
                .map(mapper::toProjection)
                .toList();

        return ResponseEntity.ok(movies);
    }

    /**
     * GET /movies?actorId={actorId}
     */
    @GetMapping(params = "actorId")
    public ResponseEntity<List<MovieProjection>> getByActor(@RequestParam Long actorId) {
        var movies = service.getByActorId(actorId).stream()
                .map(mapper::toProjection)
                .toList();

        return ResponseEntity.ok(movies);
    }

    /**
     * GET /movies?year={year}
     */
    @GetMapping(params = "year")
    public ResponseEntity<List<MovieProjection>> getByYear(@RequestParam Integer year) {
        var movies = service.getByReleaseYear(year).stream()
                .map(mapper::toProjection)
                .toList();

        return ResponseEntity.ok(movies);
    }

}
