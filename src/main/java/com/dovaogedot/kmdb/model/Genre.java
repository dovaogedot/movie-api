package com.dovaogedot.kmdb.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import com.dovaogedot.kmdb.exception.RelationExistsException;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.PreRemove;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Genre entity.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Genre extends BaseEntity {

    String name;

    @ManyToMany(mappedBy = "genres")
    @OrderBy("title, releaseYear")
    Set<Movie> movies = new HashSet<>();

    //

    @Override
    public void clearRelations() {
        movies.forEach(m -> m.getGenres().remove(this));
        movies.clear();
    }

    @PreRemove
    public void preRemove() {
        var relations = new HashMap<String, Integer>();

        if (!movies.isEmpty()) {
            relations.put("movies", movies.size());
        }

        if (!relations.isEmpty()) {
            throw new RelationExistsException("genre '" + name + "'", relations);
        }
    }

}
