package com.dovaogedot.kmdb.controllers.base;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;
import com.dovaogedot.kmdb.services.base.ActorService;
import com.dovaogedot.kmdb.services.base.GenreService;
import com.dovaogedot.kmdb.services.base.MovieService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/fill")
@RequiredArgsConstructor
@ConditionalOnProperty(name = "env", havingValue = "test")
public class FillController {

    private final MovieService movieService;
    private final GenreService genreService;
    private final ActorService actorService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void fill() {
        // Genres
        Genre action = new Genre("Action");
        Genre drama = new Genre("Drama");
        Genre comedy = new Genre("Comedy");
        Genre sciFi = new Genre("Sci-Fi");
        Genre thriller = new Genre("Thriller");
        Genre fantasy = new Genre("Fantasy");

        List.of(action, drama, comedy, sciFi, thriller, fantasy)
                .stream()
                .map(genreService::save)
                .toList();

        // Actors
        Actor tomCruise = new Actor("Tom Cruise", LocalDate.of(1962, 7, 3));
        Actor leonardoDiCaprio = new Actor("Leonardo DiCaprio", LocalDate.of(1974, 11, 11));
        Actor mattDamon = new Actor("Matt Damon", LocalDate.of(1970, 10, 8));
        Actor ryanGosling = new Actor("Ryan Gosling", LocalDate.of(1980, 11, 12));
        Actor emmaStone = new Actor("Emma Stone", LocalDate.of(1988, 11, 6));
        Actor margotRobbie = new Actor("Margot Robbie", LocalDate.of(1990, 7, 2));
        Actor joaquinPhoenix = new Actor("Joaquin Phoenix", LocalDate.of(1974, 10, 28));
        Actor timotheeChalamet = new Actor("Timothée Chalamet", LocalDate.of(1995, 12, 27));
        Actor scarlettJohansson = new Actor("Scarlett Johansson", LocalDate.of(1984, 11, 22));
        Actor anneHathaway = new Actor("Anne Hathaway", LocalDate.of(1982, 11, 12));
        Actor chrisPratt = new Actor("Chris Pratt", LocalDate.of(1979, 6, 21));
        Actor danielCraig = new Actor("Daniel Craig", LocalDate.of(1968, 3, 2));
        Actor michelleYeoh = new Actor("Michelle Yeoh", LocalDate.of(1962, 8, 6));
        Actor jesseEisenberg = new Actor("Jesse Eisenberg", LocalDate.of(1983, 10, 5));
        Actor florencePugh = new Actor("Florence Pugh", LocalDate.of(1996, 1, 3));
        Actor anaDeArmas = new Actor("Ana de Armas", LocalDate.of(1988, 4, 30));
        Actor amyAdams = new Actor("Amy Adams", LocalDate.of(1974, 8, 20));
        Actor jeremyRenner = new Actor("Jeremy Renner", LocalDate.of(1971, 1, 7));
        Actor johnDavidWashington = new Actor("John David Washington", LocalDate.of(1984, 7, 28));
        Actor robertPattinson = new Actor("Robert Pattinson", LocalDate.of(1986, 5, 13));
        Actor christianBale = new Actor("Christian Bale", LocalDate.of(1974, 1, 30));
        Actor heathLedger = new Actor("Heath Ledger", LocalDate.of(1979, 4, 4));
        Actor danielRadcliffe = new Actor("Daniel Radcliffe", LocalDate.of(1989, 7, 23));
        Actor zendaya = new Actor("Zendaya", LocalDate.of(1996, 9, 1));

        List.of(tomCruise, leonardoDiCaprio, mattDamon, ryanGosling, emmaStone, margotRobbie,
                joaquinPhoenix, timotheeChalamet, scarlettJohansson, anneHathaway, chrisPratt,
                danielCraig, michelleYeoh, jesseEisenberg, florencePugh, anaDeArmas, amyAdams,
                jeremyRenner, johnDavidWashington, robertPattinson, christianBale, heathLedger, 
                danielRadcliffe, zendaya)
                .stream()
                .map(actorService::save)
                .toList();

        // Movies (20 total, 2000–2023)
        Movie edgeOfTomorrow = new Movie("Edge of Tomorrow", 2014, 113);
        Movie grandBudapest = new Movie("The Grand Budapest Hotel", 2014, 99);
        Movie inception = new Movie("Inception", 2010, 148);
        Movie theMartian = new Movie("The Martian", 2015, 144);
        Movie parasite = new Movie("Parasite", 2019, 132);
        Movie knivesOut = new Movie("Knives Out", 2019, 130);
        Movie madMax = new Movie("Mad Max: Fury Road", 2015, 120);
        Movie arrival = new Movie("Arrival", 2016, 116);
        Movie interstellar = new Movie("Interstellar", 2014, 169);
        Movie joker = new Movie("Joker", 2019, 122);
        Movie guardians = new Movie("Guardians of the Galaxy", 2014, 121);
        Movie tenet = new Movie("Tenet", 2020, 150);
        Movie darkKnight = new Movie("The Dark Knight", 2008, 152);
        Movie superbad = new Movie("Superbad", 2007, 113);
        Movie socialNetwork = new Movie("The Social Network", 2010, 120);
        Movie getOut = new Movie("Get Out", 2017, 104);
        Movie bladeRunner2049 = new Movie("Blade Runner 2049", 2017, 164);
        Movie niceGuys = new Movie("The Nice Guys", 2016, 116);
        Movie everythingEverywhere = new Movie("Everything Everywhere All at Once", 2022, 139);
        Movie dune = new Movie("Dune", 2021, 155);
        Movie gobletOfFire = new Movie("Harry Potter and the Goblet of Fire", 2005, 157);
        Movie prisonerOfAzkaban = new Movie("Harry Potter and the Prisoner of Azkaban", 2004, 142);
        Movie sorcerersStone = new Movie("Harry Potter and the Sorcerer's Stone", 2001, 152);

        var movies = List.of(edgeOfTomorrow, grandBudapest, inception, theMartian, parasite, knivesOut, madMax,
                arrival, interstellar, joker, guardians, tenet, darkKnight, superbad, socialNetwork,
                getOut, bladeRunner2049, niceGuys, everythingEverywhere, dune, gobletOfFire, prisonerOfAzkaban, sorcerersStone)
                .stream()
                .map(movieService::save)
                .toList();

        Map<Movie, List<Genre>> movieGenres = Map.ofEntries(
                Map.entry(edgeOfTomorrow, List.of(action, sciFi)),
                Map.entry(grandBudapest, List.of(comedy, drama)),
                Map.entry(inception, List.of(action, sciFi, thriller)),
                Map.entry(theMartian, List.of(sciFi, drama)),
                Map.entry(parasite, List.of(drama, thriller)),
                Map.entry(knivesOut, List.of(comedy, thriller)),
                Map.entry(madMax, List.of(action, sciFi)),
                Map.entry(arrival, List.of(sciFi, drama)),
                Map.entry(interstellar, List.of(sciFi, drama)),
                Map.entry(joker, List.of(drama, thriller)),
                Map.entry(guardians, List.of(action, comedy, sciFi)),
                Map.entry(tenet, List.of(action, sciFi, thriller)),
                Map.entry(darkKnight, List.of(action, thriller)),
                Map.entry(superbad, List.of(comedy)),
                Map.entry(socialNetwork, List.of(drama)),
                Map.entry(getOut, List.of(thriller, comedy)),
                Map.entry(bladeRunner2049, List.of(sciFi, drama)),
                Map.entry(niceGuys, List.of(action, comedy)),
                Map.entry(everythingEverywhere, List.of(sciFi, comedy, drama)),
                Map.entry(dune, List.of(sciFi, action)),
                Map.entry(gobletOfFire, List.of(fantasy)),
                Map.entry(prisonerOfAzkaban, List.of(fantasy)),
                Map.entry(sorcerersStone, List.of(fantasy))
                );

        Map<Movie, List<Actor>> movieActors = Map.ofEntries(
                Map.entry(edgeOfTomorrow, List.of(tomCruise, emmaStone)),
                Map.entry(grandBudapest, List.of(margotRobbie)),
                Map.entry(inception, List.of(leonardoDiCaprio, anneHathaway)),
                Map.entry(theMartian, List.of(mattDamon, scarlettJohansson)),
                Map.entry(parasite, List.of(michelleYeoh)),
                Map.entry(knivesOut, List.of(danielCraig, anaDeArmas)),
                Map.entry(madMax, List.of(tomCruise, margotRobbie)),
                Map.entry(arrival, List.of(amyAdams, jeremyRenner)),
                Map.entry(interstellar, List.of(mattDamon, anneHathaway)),
                Map.entry(joker, List.of(joaquinPhoenix)),
                Map.entry(guardians, List.of(chrisPratt, scarlettJohansson)),
                Map.entry(tenet, List.of(johnDavidWashington, robertPattinson)),
                Map.entry(darkKnight, List.of(christianBale, heathLedger)),
                Map.entry(superbad, List.of(jesseEisenberg, emmaStone)),
                Map.entry(socialNetwork, List.of(jesseEisenberg)),
                Map.entry(getOut, List.of(danielCraig)),
                Map.entry(bladeRunner2049, List.of(ryanGosling)),
                Map.entry(niceGuys, List.of(ryanGosling, margotRobbie)),
                Map.entry(everythingEverywhere, List.of(michelleYeoh)),
                Map.entry(dune, List.of(timotheeChalamet, florencePugh, zendaya)),
                Map.entry(gobletOfFire, List.of(danielRadcliffe, robertPattinson)),
                Map.entry(prisonerOfAzkaban, List.of(danielRadcliffe)),
                Map.entry(sorcerersStone, List.of(danielRadcliffe))
                );

        movies.forEach(movie -> {
            var actorIds = movieActors.get(movie).stream().map(Actor::getId).toList();
            var genreIds = movieGenres.get(movie).stream().map(Genre::getId).toList();
            movieService.addActors(movie.getId(), actorIds);
            movieService.addGenres(movie.getId(), genreIds);
        });
    }

    @DeleteMapping
    public void clear() {
        movieService.getAll(Pageable.unpaged()).getContent().stream()
                .map(Movie::getId)
                .forEach(movieService::deleteByIdForce);

        genreService.getAll(Pageable.unpaged()).getContent().stream()
                .map(Genre::getId)
                .forEach(genreService::deleteByIdForce);

        actorService.getAll(Pageable.unpaged()).getContent().stream()
                .map(Actor::getId)
                .forEach(actorService::deleteByIdForce);
    }

}
