package com.dovaogedot.kmdb.mapping;

import java.util.Set;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.beans.factory.annotation.Autowired;

import com.dovaogedot.kmdb.dto.CollectionMutation;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieCreate;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieGet;
import com.dovaogedot.kmdb.dto.MovieDTO.MovieUpdate;
import com.dovaogedot.kmdb.mapping.fetcher.Fetcher;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;

import lombok.RequiredArgsConstructor;


@Mapper(componentModel = "spring")
@RequiredArgsConstructor
public abstract class MovieMapper {

    @Autowired private Fetcher<Actor> actorFetcher;
    @Autowired private Fetcher<Genre> genreFetcher;

    @Mapping(target = "actors", ignore = true)
    @Mapping(target = "genres", ignore = true)
    public abstract Movie fromDto(MovieCreate dto);

    @AfterMapping
    public void afterFromDto(MovieCreate dto, @MappingTarget Movie movie) {
        var genres = genreFetcher.fetch(dto.getGenres());
        movie.getGenres().addAll(genres);
        
        var actors = actorFetcher.fetch(dto.getActors());
        movie.getActors().addAll(actors);
    }

    public abstract MovieGet toDto(Movie movie);

    public String actorToString(Actor actor) {
        return actor.getName();
    }

    public String genreToString(Genre genre) {
        return genre.getName();
    }

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "genres", ignore = true)
    @Mapping(target = "actors", ignore = true)
    public abstract Movie update(@MappingTarget Movie target, MovieUpdate source);

    @AfterMapping
    public void afterUpdate(@MappingTarget Movie movie, MovieUpdate source) {
        source.getGenreOperations().stream()
                .forEachOrdered(mutation -> performMutation(movie.getGenres(), mutation, genreFetcher));
        source.getActorOperations().stream()
                .forEachOrdered(mutation -> performMutation(movie.getActors(), mutation, actorFetcher));
    }

    public <T> void performMutation(Set<T> set, CollectionMutation mutation, Fetcher<T> fetcher) {
        var operation = mutation.getOperation();
        var ids = mutation.getIds();
        var entities = fetcher.fetch(ids);

        switch (operation) {
            case ADD -> set.addAll(entities);
            case REMOVE -> set.removeAll(entities);
            case CLEAR -> set.clear();
            case XOR -> set.retainAll(entities);
        };
    }
}
