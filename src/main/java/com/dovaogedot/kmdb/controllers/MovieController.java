package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;
import com.dovaogedot.kmdb.services.MovieService;


/**
 * REST controller for {@link Movie} resource
 */
@RestController
@RequestMapping("/movies")
public class MovieController extends BaseController<Movie, Long> {

    private final MovieService service;

    public MovieController(MovieService service) {
        super(service);
        this.service = service;
    }

    /**
     * POST /movies/{id}/genres
     */
    @PostMapping("/{id}/genres")
    public void addGenre(@PathVariable Long id, @RequestBody List<Long> genreIds) {
        service.addGenres(id, genreIds);
    }

    /**
     * GET /movies/{id}/genres
     */
    @GetMapping("/{id}/genres")
    public List<Genre> getGenres(@PathVariable Long id) {
        var genres = service.getById(id).getGenres();
        return List.copyOf(genres);
    }

    /**
     * DELETE /movies/{id}/genres/{genreId}
     */
    @DeleteMapping("/{id}/genres/{genreId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGenre(@PathVariable Long id, @PathVariable Long genreId) {
        service.deleteGenre(id, genreId);
    }

    /**
     * POST /movies/{id}/actors
     */
    @PostMapping("/{id}/actors")
    public void addActor(@PathVariable Long id, @RequestBody List<Long> actorIds) {
        service.addActors(id, actorIds);
    }

    /**
     * GET /movies/{id}/actors
     */
    @GetMapping("/{id}/actors")
    public List<Actor> getActors(@PathVariable Long id) {
        var actors = service.getById(id).getActors();
        return List.copyOf(actors);
    }

    /**
     * DELETE /movies/{id}/actors/{actorId}
     */
    @DeleteMapping("/{id}/actors/{actorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(@PathVariable Long id, @PathVariable Long actorId) {
        service.deleteActor(id, actorId);
    }

    /**
     * GET /movies?genreId={genreId}
     */
    @GetMapping(params = "genreId")
    public List<Movie> getByGenre(@RequestParam Long genreId) {
        return service.getByGenreId(genreId);
    }

    /**
     * GET /movies?actorId={actorId}
     */
    @GetMapping(params = "actorId")
    public List<Movie> getByActor(@RequestParam Long actorId) {
        return service.getByActorId(actorId);
    }

    /**
     * GET /movies?year={year}
     */
    @GetMapping(params = "year")
    public List<Movie> getByYear(@RequestParam Integer year) {
        return service.getByReleaseYear(year);
    }

}
