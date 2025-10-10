package com.dovaogedot.kmdb.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.service.ActorService;
import com.dovaogedot.kmdb.service.GenreService;
import com.dovaogedot.kmdb.service.MovieService;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorCreate;
import com.dovaogedot.kmdb.dto.ActorDTO.ActorGet;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreCreate;
import com.dovaogedot.kmdb.dto.GenreDTO.GenreGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieCreate;

import lombok.RequiredArgsConstructor;

/**
 * Controller to set or delete mock data. To enable, set <code>env=test</code>
 * in <code>application.properties</code> file.
 */
@RestController
@RequestMapping("/api/fill")
@RequiredArgsConstructor
@ConditionalOnProperty(name = "env", havingValue = "test")
public class FillController {

    private final MovieService movieService;
    private final GenreService genreService;
    private final ActorService actorService;

    /**
     * Fill the database with mock data.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void fill() {
        // Genres
        var genres = genreService.saveAll(List.of(
                new GenreCreate("Action"),
                new GenreCreate("Drama"),
                new GenreCreate("Comedy"),
                new GenreCreate("Sci-Fi"),
                new GenreCreate("Thriller"),
                new GenreCreate("Fantasy")))
                .getContent().stream()
                .collect(Collectors.toMap(GenreGet::getName, GenreGet::getId));

        // Actors
        var actors = actorService.saveAll(List.of(
                new ActorCreate("Tom Cruise", "1962-07-03"),
                new ActorCreate("Leonardo DiCaprio", "1974-11-11"),
                new ActorCreate("Matt Damon", "1970-10-08"),
                new ActorCreate("Ryan Gosling", "1980-11-12"),
                new ActorCreate("Emma Stone", "1988-11-06"),
                new ActorCreate("Margot Robbie", "1990-07-02"),
                new ActorCreate("Joaquin Phoenix", "1974-10-28"),
                new ActorCreate("Timothée Chalamet", "1995-12-27"),
                new ActorCreate("Scarlett Johansson", "1984-11-02"),
                new ActorCreate("Anne Hathaway", "1982-11-12"),
                new ActorCreate("Chris Pratt", "1979-06-21"),
                new ActorCreate("Daniel Craig", "1968-03-02"),
                new ActorCreate("Michelle Yeoh", "1962-08-06"),
                new ActorCreate("Jesse Eisenberg", "1983-10-05"),
                new ActorCreate("Florence Pugh", "1996-01-03"),
                new ActorCreate("Ana de Armas", "1988-04-30"),
                new ActorCreate("Amy Adams", "1974-08-20"),
                new ActorCreate("Jeremy Renner", "1971-01-07"),
                new ActorCreate("John David Washington", "1984-07-08"),
                new ActorCreate("Robert Pattinson", "1986-05-13"),
                new ActorCreate("Christian Bale", "1974-01-30"),
                new ActorCreate("Heath Ledger", "1979-04-04"),
                new ActorCreate("Daniel Radcliffe", "1989-07-23"),
                new ActorCreate("Zendaya", "1996-09-01")))
                .getContent().stream()
                .collect(Collectors.toMap(ActorGet::getName, ActorGet::getId));

        // Movies (20 total, 2000–2023)
        movieService.saveAll(List.of(
                new MovieCreate("Edge of Tomorrow", 2014, 113,
                        select(genres, "Action", "Sci-Fi"),
                        select(actors, "Tom Cruise", "Emma Stone")),
                new MovieCreate("The Grand Budapest Hotel", 2014, 99,
                        select(genres, "Comedy", "Drama"),
                        select(actors, "Margot Robbie")),
                new MovieCreate("Inception", 2010, 148,
                        select(genres, "Action", "Sci-Fi", "Thriller"),
                        select(actors, "Leonardo DiCaprio", "Anne Hathaway")),
                new MovieCreate("The Martian", 2015, 144,
                        select(genres, "Sci-Fi", "Drama"),
                        select(actors, "Matt Damon", "Scarlett Johansson")),
                new MovieCreate("Parasite", 2019, 132,
                        select(genres, "Drama", "Thriller"),
                        select(actors, "Michelle Yeoh")),
                new MovieCreate("Knives Out", 2019, 130,
                        select(genres, "Comedy", "Thriller"),
                        select(actors, "Daniel Craig", "Ana de Armas")),
                new MovieCreate("Mad Max: Fury Road", 2015, 120,
                        select(genres, "Action", "Sci-Fi"),
                        select(actors, "Tom Cruise", "Margot Robbie")),
                new MovieCreate("Arrival", 2016, 116,
                        select(genres, "Sci-Fi", "Drama"),
                        select(actors, "Amy Adams", "Jeremy Renner")),
                new MovieCreate("Interstellar", 2014, 169,
                        select(genres, "Sci-Fi", "Drama"),
                        select(actors, "Matt Damon", "Anne Hathaway")),
                new MovieCreate("Joker", 2019, 122,
                        select(genres, "Drama", "Thriller"),
                        select(actors, "Joaquin Phoenix")),
                new MovieCreate("Guardians of the Galaxy", 2014, 121,
                        select(genres, "Action", "Comedy", "Sci-Fi"),
                        select(actors, "Chris Pratt", "Scarlett Johansson")),
                new MovieCreate("Tenet", 2020, 150,
                        select(genres, "Action", "Sci-Fi", "Thriller"),
                        select(actors, "John David Washington", "Robert Pattinson")),
                new MovieCreate("The Dark Knight", 2008, 152,
                        select(genres, "Action", "Thriller"),
                        select(actors, "Christian Bale", "Heath Ledger")),
                new MovieCreate("Superbad", 2007, 113,
                        select(genres, "Comedy"),
                        select(actors, "Jesse Eisenberg", "Emma Stone")),
                new MovieCreate("The Social Network", 2010, 120,
                        select(genres, "Drama"),
                        select(actors, "Jesse Eisenberg")),
                new MovieCreate("Get Out", 2017, 104,
                        select(genres, "Thriller", "Comedy"),
                        select(actors, "Daniel Craig")),
                new MovieCreate("Blade Runner 2049", 2017, 164,
                        select(genres, "Sci-Fi", "Drama"),
                        select(actors, "Ryan Gosling")),
                new MovieCreate("The Nice Guys", 2016, 116,
                        select(genres, "Action", "Comedy"),
                        select(actors, "Ryan Gosling", "Margot Robbie")),
                new MovieCreate("Everything Everywhere All at Once", 2022, 139,
                        select(genres, "Sci-Fi", "Comedy", "Drama"),
                        select(actors, "Michelle Yeoh")),
                new MovieCreate("Dune", 2021, 155,
                        select(genres, "Sci-Fi", "Action"),
                        select(actors, "Timothée Chalamet", "Florence Pugh", "Zendaya")),
                new MovieCreate("Harry Potter and the Goblet of Fire", 2005, 157,
                        select(genres, "Fantasy"),
                        select(actors, "Daniel Radcliffe", "Robert Pattinson")),
                new MovieCreate("Harry Potter and the Prisoner of Azkaban", 2004, 142,
                        select(genres, "Fantasy"),
                        select(actors, "Daniel Radcliffe")),
                new MovieCreate("Harry Potter and the Sorcerer's Stone", 2001, 152,
                        select(genres, "Fantasy"),
                        select(actors, "Daniel Radcliffe"))));
    }

    /**
     * Maps a set of values to a set of ids from a map. In other words, if
     * {@link Map#get} accepted an array of keys.
     */
    private Set<Long> select(Map<String, Long> collection, String... values) {
        return Arrays.stream(values).map(collection::get).collect(Collectors.toSet());
    }

    /**
     * Deletes all mock data.
     */
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void clear() {
        movieService.findAll(Pageable.unpaged()).getContent().stream()
                .map(MovieGet::getId)
                .forEach(movieService::deleteByIdForce);

        genreService.findAll(Pageable.unpaged()).getContent().stream()
                .map(GenreGet::getId)
                .forEach(genreService::deleteByIdForce);

        actorService.findAll(Pageable.unpaged()).getContent().stream()
                .map(ActorGet::getId)
                .forEach(actorService::deleteByIdForce);
    }

}
