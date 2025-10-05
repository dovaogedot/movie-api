package com.dovaogedot.kmdb.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.dto.ActorDTO;
import com.dovaogedot.kmdb.dto.GenreDTO;
import com.dovaogedot.kmdb.dto.MovieDTO;
import com.dovaogedot.kmdb.mapping.ActorMapper;
import com.dovaogedot.kmdb.mapping.GenreMapper;
import com.dovaogedot.kmdb.mapping.MovieMapper;
import com.dovaogedot.kmdb.model.Movie;
import com.dovaogedot.kmdb.services.MovieService;


/**
 * REST controller for {@link Movie} resource
 */
@RestController
@RequestMapping("/movies")
public class MovieController extends BaseController<Movie, Long, MovieDTO> {

    private final MovieService service;
    private final MovieMapper mapper;
    private final GenreMapper genreMapper;
    private final ActorMapper actorMapper;

    public MovieController(MovieService service, MovieMapper mapper, GenreMapper genreMapper, ActorMapper actorMapper) {
        super(service, mapper);
        this.service = service;
        this.mapper = mapper;
        this.genreMapper = genreMapper;
        this.actorMapper = actorMapper;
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
    public List<GenreDTO> getGenres(@PathVariable Long id) {
        var genres = service.getById(id).getGenres().stream()
                .map(genreMapper::toDto)
                .toList();

        return genres;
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
    public List<ActorDTO> getActors(@PathVariable Long id) {
        var actors = service.getById(id).getActors().stream()
                .map(actorMapper::toDto)
                .toList();

        return actors;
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
    public List<MovieDTO> getByGenre(@RequestParam Long genreId) {
        var movies = service.getByGenreId(genreId).stream()
                .map(mapper::toDto)
                .toList();

        return movies;
    }

    /**
     * GET /movies?actorId={actorId}
     */
    @GetMapping(params = "actorId")
    public List<MovieDTO> getByActor(@RequestParam Long actorId) {
        var movies = service.getByActorId(actorId).stream()
                .map(mapper::toDto)
                .toList();

        return movies;
    }

    /**
     * GET /movies?year={year}
     */
    @GetMapping(params = "year")
    public List<MovieDTO> getByYear(@RequestParam Integer year) {
        var movies = service.getByReleaseYear(year).stream()
                .map(mapper::toDto)
                .toList();

        return movies;
    }

}
