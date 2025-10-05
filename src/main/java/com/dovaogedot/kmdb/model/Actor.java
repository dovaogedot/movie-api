package com.dovaogedot.kmdb.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import com.dovaogedot.kmdb.exceptions.RelationExistsException;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PreRemove;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Entity
@Getter @Setter
public class Actor extends BaseEntity<Long> {

    @NotEmpty
    private String name;

    @NotNull
    private LocalDate birthDate;

    // relations

    @ManyToMany(mappedBy = "actors")
    private final Set<Movie> movies = new HashSet<>();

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
