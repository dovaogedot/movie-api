package com.dovaogedot.kmdb.controllers.base;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;
import com.dovaogedot.kmdb.services.base.MovieService;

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
    public Page<Genre> getGenres(@PathVariable Long id, Pageable page) {
        return service.findGenresById(id, page);
    }

    /**
     * DELETE /movies/{id}/genres/{genreId}
     */
    @DeleteMapping("/{id}/genres/{genreId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGenre(@PathVariable Long id, @PathVariable Long genreId) {
        service.removeGenre(id, genreId);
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
    public Page<Actor> getActors(@PathVariable Long id, Pageable page) {
        return service.findActorsById(id, page);
    }

    /**
     * DELETE /movies/{id}/actors/{actorId}
     */
    @DeleteMapping("/{id}/actors/{actorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(@PathVariable Long id, @PathVariable Long actorId) {
        service.removeActor(id, actorId);
    }

    /**
     * GET /movies?genreId={genreId}
     */
    @GetMapping(params = "genreId")
    public Page<Movie> getByGenre(@RequestParam Long genreId, Pageable page) {
        return service.findByGenreId(genreId, page);
    }

    /**
     * GET /movies?actorId={actorId}
     */
    @GetMapping(params = "actorId")
    public Page<Movie> getByActor(@RequestParam Long actorId, Pageable page) {
        return service.findByActorId(actorId, page);
    }

    /**
     * GET /movies?year={year}
     */
    @GetMapping(params = "year")
    public Page<Movie> getByYear(@RequestParam Integer year, Pageable page) {
        return service.findByReleaseYear(year, page);
    }

    /**
     * Search movies by title
     */
    @GetMapping("/search")
    public Page<Movie> searchByTitle(@RequestParam String title, Pageable page) {
        return service.searchByTitle(title, page);
    }
}
