package com.dovaogedot.kmdb.model;

import java.time.LocalDate;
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
 * Actor entity.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Actor extends BaseEntity {

    String name;
    LocalDate birthDate;

    @ManyToMany(mappedBy = "actors")
    @OrderBy("title, releaseYear")
    final Set<Movie> movies = new HashSet<>();

    //

    @Override
    public void clearRelations() {
        movies.forEach(m -> m.getActors().remove(this));
        movies.clear();
    }

    @PreRemove
    public void preRemove() {
        var relations = new HashMap<String, Integer>();

        if (!movies.isEmpty()) {
            relations.put("movies", movies.size());
        }

        if (!relations.isEmpty()) {
            throw new RelationExistsException("actor '" + name + "'", relations);
        }
    }

}
