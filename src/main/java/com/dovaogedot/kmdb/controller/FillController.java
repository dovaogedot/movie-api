package com.dovaogedot.kmdb.controller;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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

import static com.dovaogedot.kmdb.controller.FillController.Actors.*;
import static com.dovaogedot.kmdb.controller.FillController.Genres.*;

/**
 * Controller to create and delete mock data.
 */
@RestController
@RequestMapping("/api/fill")
@RequiredArgsConstructor
public class FillController {

    private final MovieService movieService;
    private final GenreService genreService;
    private final ActorService actorService;

    @RequiredArgsConstructor
    enum Genres {
        Action(
                "Action"),
        Drama(
                "Drama"),
        Comedy(
                "Comedy"),
        SciFi(
                "Sci-Fi"),
        Thriller(
                "Thriller"),
        Cyberpunk(
                "Cyberpunk"),
        Fantasy(
                "Fantasy"),
                ;

        public long id;
        public final String name;
    }

    @RequiredArgsConstructor
    enum Actors {
        JessicaChastain(
                "Jessica Chastain",
                "1977-03-24"),
        ChrisEvans(
                "Chris Evans",
                "1981-06-13"),
        CillianMurphy(
                "Cillian Murphy",
                "1976-05-25"),
        MatthewMcConaughey(
                "Matthew McConaughey",
                "1969-11-04"),
        TomHardy(
                "Tom Hardy",
                "1977-09-15"),
        EmilyBlunt(
                "Emily Blunt",
                "1983-02-23"),
        EllenPage(
                "Ellen Page",
                "1987-02-21"),
        LaurenceFishburne(
                "Laurence Fishburne",
                "1961-07-30"),
        KeanuReeves(
                "Keanu Reeves",
                "1964-09-02"),
        TomCruise(
                "Tom Cruise",
                "1962-07-03"),
        LeonardoDiCaprio(
                "Leonardo DiCaprio",
                "1974-11-11"),
        MattDamon(
                "Matt Damon",
                "1970-10-08"),
        RyanGosling(
                "Ryan Gosling",
                "1980-11-12"),
        EmmaStone(
                "Emma Stone",
                "1988-11-06"),
        MargotRobbie(
                "Margot Robbie",
                "1990-07-02"),
        JoaquinPhoenix(
                "Joaquin Phoenix",
                "1974-10-28"),
        TimothéeChalamet(
                "Timothée Chalamet",
                "1995-12-27"),
        ScarlettJohansson(
                "Scarlett Johansson",
                "1984-11-02"),
        AnneHathaway(
                "Anne Hathaway",
                "1982-11-12"),
        Chris(
                "Chris Pratt",
                "1979-06-21"),
        DanielCraig(
                "Daniel Craig",
                "1968-03-02"),
        MichelleYeoh(
                "Michelle Yeoh",
                "1962-08-06"),
        JesseEisenberg(
                "Jesse Eisenberg",
                "1983-10-05"),
        FlorencePugh(
                "Florence Pugh",
                "1996-01-03"),
        AnadeArmas(
                "Ana de Armas",
                "1988-04-30"),
        AmyAdams(
                "Amy Adams",
                "1974-08-20"),
        JeremyRenner(
                "Jeremy Renner",
                "1971-01-07"),
        JohnDavidWashington(
                "John David Washington",
                "1984-07-08"),
        RobertPattinson(
                "Robert Pattinson",
                "1986-05-13"),
        ChristianBale(
                "Christian Bale",
                "1974-01-30"),
        HeathLedger(
                "Heath Ledger",
                "1979-04-04"),
        DanielRadcliffe(
                "Daniel Radcliffe",
                "1989-07-23"),
        Zendaya(
                "Zendaya",
                "1996-09-01"),
        BenicioDelToro(
                "Benicio Del Toro",
                "1967-02-19"),
        WillemDafoe(
                "Willem Dafoe",
                "1955-07-22"),
        TobeyMaguire(
                "Tobey Maguire",
                "1975-07-27"),
        BruceWillis(
                "Bruce Willis",
                "1995-03-19"),
        MerylStreep(
                "Meryl Streep",
                "1949-06-22"),
                ;

        public long id;
        public final String name;
        public final String birthDate;
    }

    @RequiredArgsConstructor
    enum Movies {
        TheMatrix(
                "The Matrix",
                1999, 136,
                List.of(Action, SciFi, Cyberpunk),
                List.of(KeanuReeves, LaurenceFishburne)),
        EdgeofTomorrow(
                "Edge of Tomorrow",
                2014, 113,
                List.of(Action, SciFi),
                List.of(TomCruise, EmilyBlunt)),
        ThePhoenicianScheme(
                "The Phoenician Scheme",
                2025, 101,
                List.of(Comedy, Thriller),
                List.of(WillemDafoe, BenicioDelToro)),
        SpiderMan(
                "Spider-Man",
                2002, 121,
                List.of(Action, SciFi),
                List.of(WillemDafoe, TobeyMaguire)),
        Inception(
                "Inception",
                2010, 148,
                List.of(Action, SciFi, Thriller),
                List.of(LeonardoDiCaprio, EllenPage, TomHardy)),
        TheMartian(
                "The Martian",
                2015, 144,
                List.of(SciFi, Drama),
                List.of(MattDamon, JessicaChastain)),
        KnivesOut(
                "Knives Out",
                2019, 130,
                List.of(Comedy, Thriller),
                List.of(DanielCraig, AnadeArmas, ChrisEvans)),
        MadMaxFuryRoad(
                "Mad Max: Fury Road",
                2015, 120,
                List.of(Action, SciFi),
                List.of(TomHardy)),
        Arrival(
                "Arrival",
                2016, 116,
                List.of(SciFi, Drama),
                List.of(AmyAdams, JeremyRenner)),
        Interstellar(
                "Interstellar",
                2014, 169,
                List.of(SciFi, Drama),
                List.of(MattDamon, JessicaChastain, MatthewMcConaughey, TimothéeChalamet)),
        Tenet(
                "Tenet",
                2020, 150,
                List.of(Action, SciFi, Thriller),
                List.of(JohnDavidWashington, RobertPattinson)),
        TheDarkKnight(
                "The Dark Knight",
                2008, 152,
                List.of(Action, Thriller),
                List.of(ChristianBale, HeathLedger)),
        Superbad(
                "Superbad",
                2007, 113,
                List.of(Comedy),
                List.of(JesseEisenberg, EmmaStone)),
        TheSocialNetwork(
                "The Social Network",
                2010, 120,
                List.of(Drama),
                List.of(JesseEisenberg)),
        BladeRunner2049(
                "Blade Runner 2049",
                2017, 164,
                List.of(SciFi, Drama),
                List.of(RyanGosling, AnadeArmas)),
        TheNiceGuys(
                "The Nice Guys",
                2016, 116,
                List.of(Action, Comedy),
                List.of(RyanGosling)),
        EverythingEverywhereAllatOnce(
                "Everything Everywhere All at Once",
                2022, 139,
                List.of(SciFi, Comedy, Drama),
                List.of(MichelleYeoh)),
        Dune(
                "Dune",
                2021, 155,
                List.of(SciFi, Action),
                List.of(TimothéeChalamet, FlorencePugh, Zendaya)),
        HarryPotterandtheGobletofFire(
                "Harry Potter and the Goblet of Fire",
                2005, 157,
                List.of(Fantasy),
                List.of(DanielRadcliffe, RobertPattinson)),
        HarryPotterandthePrisonerofAzkaban(
                "Harry Potter and the Prisoner of Azkaban",
                2004, 142,
                List.of(Fantasy),
                List.of(DanielRadcliffe)),
        HarryPotterandtheSorcerersStone(
                "Harry Potter and the Sorcerer's Stone",
                2001, 152,
                List.of(Fantasy),
                List.of(DanielRadcliffe)),
        DieHard(
                "Die Hard",
                1988, 132,
                List.of(Action, Comedy),
                List.of(BruceWillis)),
        MissionImpossible(
                "Mission: Impossible",
                1996, 110,
                List.of(Action),
                List.of(TomCruise)),
        TheDevilWearsPrada(
                "The Devil Wears Prada",
                2006, 109,
                List.of(Drama, Comedy),
                List.of(AnneHathaway, EmilyBlunt, MerylStreep)),
        MammaMia(
                "Mamma Mia!",
                2008, 108,
                List.of(Comedy),
                List.of(MerylStreep)),
        TheIronLady(
                "The Iron Lady",
                2011, 105,
                List.of(Drama),
                List.of(MerylStreep)),
                ;

        public final String title;
        public final int releaseYear;
        public final int duration;
        public final List<Genres> genres;
        public final List<Actors> actors;
    }

    /**
     * Fill the database with mock data.
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void fill() {
        // Save genres
        var genres = Genres.values();
        var genres_id = genreService.saveAll(
                Arrays.stream(genres)
                        .map(g -> new GenreCreate(g.name))
                        .toList())
                .map(g -> g.getId())
                .toList();

        // Assign IDs
        for (var i = 0; i < genres_id.size(); i++) {
            genres[i].id = genres_id.get(i);
        }

        // Save actors
        var actors = Actors.values();
        var actors_id = actorService.saveAll(
                Arrays.stream(actors)
                        .map(actor -> new ActorCreate(actor.name, actor.birthDate))
                        .toList())
                .map(g -> g.getId())
                .toList();

        // Assign IDs
        for (var i = 0; i < actors_id.size(); i++) {
            actors[i].id = actors_id.get(i);
        }

        // Save movies
        var movies = Movies.values();
        movieService.saveAll(
                Arrays.stream(movies)
                        .map(movie -> new MovieCreate(
                                movie.title,
                                movie.releaseYear,
                                movie.duration,
                                movie.genres.stream().map(g -> g.id).collect(Collectors.toSet()),
                                movie.actors.stream().map(a -> a.id).collect(Collectors.toSet())))
                        .toList());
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
