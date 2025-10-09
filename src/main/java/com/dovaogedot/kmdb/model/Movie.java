package com.dovaogedot.kmdb.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import com.dovaogedot.kmdb.exception.RelationExistsException;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PreRemove;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Movie extends BaseEntity {

    private String title;
    private int releaseYear;
    private int duration;

    @ManyToMany
    @JoinTable(
        name = "movie_genre",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id"))
    @OrderBy("name")
    private Set<Genre> genres = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "movie_actor",
        joinColumns = @JoinColumn(name = "movie_id"),
        inverseJoinColumns = @JoinColumn(name = "actor_id"))
    @OrderBy("name, birthDate")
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
