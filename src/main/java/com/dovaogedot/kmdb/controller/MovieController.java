package com.dovaogedot.kmdb.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieCreate;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieUpdate;
import com.dovaogedot.kmdb.service.ActorService;
import com.dovaogedot.kmdb.service.MovieService;

/**
 * REST controller for {@link Movie} resource
 */
@RestController
@RequestMapping("/api/movies")
public class MovieController extends BaseController<MovieCreate, MovieGet, MovieUpdate> {

    private final MovieService movieService;
    private final ActorService actorService;

    public MovieController(MovieService service, ActorService actorService) {
        super(service);
        this.movieService = service;
        this.actorService = actorService;
    }

    /**
     * Retrieves movies of a given genre.
     *
     * @param genre actor id
     * @return page of movies associated with the actor
     */
    @GetMapping(params = "genre")
    public Page<MovieGet> getByGenre(@RequestParam long genre, Pageable page) {
        return movieService.findByGenresId(genre, page);
    }

    /**
     * Retrieves movies released in a given year.
     * 
     * @param year release year
     * @return page of movies released in a given year
     */
    @GetMapping(params = "year")
    public Page<MovieGet> getByYear(@RequestParam int year, Pageable page) {
        return movieService.findByReleaseYear(year, page);
    }

    /**
     * Retrieves movies in which an actor with give id has starred.
     * 
     * @param actor actor id
     * @return page of movies in which an actor has starred
     */
    @GetMapping(params = "actor")
    public Page<MovieGet> getByActor(@RequestParam long actor, Pageable page) {
        return actorService.findMoviesByActorId(actor, page);
    }

    /**
     * Retrieves actors which have starred in a movie with given id.
     * 
     * @param id movie id
     * @return actors which have starred in the movie
     */
    @GetMapping("/{id}/actors")
    public Page<ActorGet> getActors(@PathVariable long id, Pageable page) {
        return movieService.findActorsByMoviesId(id, page);
    }

    /**
     * Search movies by title containing provided text, case insensitive.
     *
     * @param title text to search
     * @return page of movies matching the given text in their title
     */
    @GetMapping("/search")
    public Page<MovieGet> searchByTitle(@RequestParam String title, Pageable page) {
        return movieService.searchByTitle(title, page);
    }
}
