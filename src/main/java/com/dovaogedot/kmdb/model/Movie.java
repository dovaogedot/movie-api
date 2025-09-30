package com.dovaogedot.kmdb.model;

import java.util.HashSet;
import java.util.Set;

import com.dovaogedot.kmdb.exceptions.RelationExistsException;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PreRemove;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import lombok.Getter;
import lombok.Setter;


@Entity
public class Movie extends KmdbEntity {

    @NotEmpty 
    @Getter @Setter
    private String title;

    @NotNull @Positive
    @Getter @Setter
    private int releaseYear;

    @NotNull @Positive
    @Getter @Setter
    private int duration;

    // relations

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "movie_genre",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    @Getter
    private Set<Genre> genres = new HashSet<>();

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "movie_actor",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id")
    )
    @Getter
    private Set<Actor> actors = new HashSet<>();


    @PreRemove
    private void preRemove() {
        if (!actors.isEmpty()) {
            throw new RelationExistsException(
                "Cannot delete movie '" + title + "'' because it has " + actors.size() + "associated actors");
        }

        if (!genres.isEmpty()) {
            throw new RelationExistsException(
                "Cannot delete movie '" + title + "'' because it has " + genres.size() + "associated genres");
        }
    }
}
