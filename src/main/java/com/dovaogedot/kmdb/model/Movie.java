package com.dovaogedot.kmdb.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import com.dovaogedot.kmdb.exceptions.RelationExistsException;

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
@Getter @Setter
public class Movie extends BaseEntity<Long> {

    @NotEmpty 
    private String title;

    @NotNull @Positive
    private int releaseYear;

    @NotNull @Positive
    private int duration;

    // relations

    @ManyToMany
    @JoinTable(
        name = "movie_genre",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id"))
    private Set<Genre> genres = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "movie_actor",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id"))
    private Set<Actor> actors = new HashSet<>();

    //

    @Override
    public void clearRelations() {
        actors.forEach(a -> a.getMovies().remove(this));
        actors.clear();

        genres.forEach(g -> g.getMovies().remove(this));
        genres.clear();
    }

    @PreRemove
    public void preRemove() {
        var relations = new HashMap<String, Integer>();
        
        if (!actors.isEmpty()) {
            relations.put("actors", actors.size());
        }

        if (!genres.isEmpty()) {
            relations.put("genres", genres.size());
        }

        if (!relations.isEmpty()) {
            throw new RelationExistsException("movie '" + title + "'", relations);
        }
    }
}
