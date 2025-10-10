package com.dovaogedot.kmdb.mapping.impl;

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
import com.dovaogedot.kmdb.mapping.MovieMapper;
import com.dovaogedot.kmdb.mapping.fetcher.Fetcher;
import com.dovaogedot.kmdb.model.Actor;
import com.dovaogedot.kmdb.model.Genre;
import com.dovaogedot.kmdb.model.Movie;

import lombok.RequiredArgsConstructor;

/**
 * MapStruct implementation of {@link MovieMapper}.
 */
@Mapper(componentModel = "spring")
@RequiredArgsConstructor
public abstract class MovieMapperImpl implements MovieMapper {

    @Autowired
    private Fetcher<Actor> actorFetcher;
    @Autowired
    private Fetcher<Genre> genreFetcher;

    @Override
    @Mapping(target = "actors", ignore = true)
    @Mapping(target = "genres", ignore = true)
    public abstract Movie fromDto(MovieCreate dto);

    @Override
    public abstract MovieGet toDto(Movie movie);

    @Override
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "genres", ignore = true)
    @Mapping(target = "actors", ignore = true)
    public abstract Movie update(@MappingTarget Movie target, MovieUpdate source);

    /**
     * Attach genres and actors to the movie after initial convertion from DTO to
     * entity.
     * 
     * @param dto   original movie DTO
     * @param movie movie entity with unset actors and genres
     */
    @AfterMapping
    protected void afterFromDto(MovieCreate dto, @MappingTarget Movie movie) {
        var genres = genreFetcher.fetch(dto.getGenres());
        movie.getGenres().addAll(genres);

        var actors = actorFetcher.fetch(dto.getActors());
        movie.getActors().addAll(actors);
    }

    protected String actorToString(Actor actor) {
        return actor.getName();
    }

    protected String genreToString(Genre genre) {
        return genre.getName();
    }

    /**
     * Perform requested mutations on genres and actors. See {@link CollectionMutation}
     * 
     * @param source DTO with operations on genres and actors
     * @param movie  entity to be updated
     */
    @AfterMapping
    protected void afterUpdate(MovieUpdate source, @MappingTarget Movie movie) {
        source.getGenreMutations().stream()
                .forEachOrdered(mutation -> performMutation(movie.getGenres(), mutation, genreFetcher));
        source.getActorMutations().stream()
                .forEachOrdered(mutation -> performMutation(movie.getActors(), mutation, actorFetcher));
    }

    private <T> void performMutation(Set<T> set, CollectionMutation mutation, Fetcher<T> fetcher) {
        var operation = mutation.getOperation();
        var ids = mutation.getIds();
        var entities = fetcher.fetch(ids);

        switch (operation) {
            case ADD -> set.addAll(entities);
            case REMOVE -> set.removeAll(entities);
            case CLEAR -> set.clear();
            case XOR -> set.retainAll(entities);
        }
    }

}
