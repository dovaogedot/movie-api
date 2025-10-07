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
     * Adds genres to a movie.
     * 
     * @param id       movie id
     * @param genreIds list of genre ids to add
     */
    @PostMapping("/{id}/genres")
    public void addGenre(@PathVariable Long id, @RequestBody List<Long> genreIds) {
        service.addGenres(id, genreIds);
    }

    /**
     * Retrieves genres associated with a movie.
     *
     * @param id movie id
     * @return page of genres associated with the movie
     */
    @GetMapping("/{id}/genres")
    public Page<Genre> getGenres(@PathVariable Long id, Pageable page) {
        return service.findGenresById(id, page);
    }

    /**
     * Removes a genre from a movie.
     *
     * @param id      movie id
     * @param genreId genre id to remove
     */
    @DeleteMapping("/{id}/genres/{genreId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGenre(@PathVariable Long id, @PathVariable Long genreId) {
        service.removeGenre(id, genreId);
    }

    /**
     * Adds actors to a movie.
     *
     * @param id       movie id
     * @param actorIds list of actor ids to add
     */
    @PostMapping("/{id}/actors")
    public void addActor(@PathVariable Long id, @RequestBody List<Long> actorIds) {
        service.addActors(id, actorIds);
    }

    /**
     * Retrieves actors associated with a movie.
     * 
     * @param id movie id
     * @return actors associated with the movie
     */
    @GetMapping("/{id}/actors")
    public Page<Actor> getActors(@PathVariable Long id, Pageable page) {
        return service.findActorsById(id, page);
    }

    /**
     * Removes an actor from a movie.
     *
     * @param id      movie id
     * @param actorId actor id to remove
     */
    @DeleteMapping("/{id}/actors/{actorId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActor(@PathVariable Long id, @PathVariable Long actorId) {
        service.removeActor(id, actorId);
    }

    /**
     * Retrieves movies of a given genre.
     *
     * @param genre actor id
     * @return page of movies associated with the actor
     */
    @GetMapping(params = "genre")
    public Page<Movie> getByGenre(@RequestParam Long genre, Pageable page) {
        return service.findByGenreId(genre, page);
    }

    /**
     * Retrieves movies in which an actor starred.
     * 
     * @param actor actor id
     * @return page of movies in which an actor starred
     */
    @GetMapping(params = "actor")
    public Page<Movie> getByActor(@RequestParam Long actor, Pageable page) {
        return service.findByActorId(actor, page);
    }

    /**
     * Retrieves movies released in a given year.
     * 
     * @param year release year
     * @return page of movies released in a given year
     */
    @GetMapping(params = "year")
    public Page<Movie> getByYear(@RequestParam Integer year, Pageable page) {
        return service.findByReleaseYear(year, page);
    }

    /**
     * Search movies by title containing provided string, case insensitive.
     *
     * @param title movie title
     * @return page of movies matching the given title
     */
    @GetMapping("/search")
    public Page<Movie> searchByTitle(@RequestParam String title, Pageable page) {
        return service.searchByTitle(title, page);
    }
}
