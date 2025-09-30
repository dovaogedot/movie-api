package com.dovaogedot.kmdb.model;

import java.util.HashSet;
import java.util.Set;

import com.dovaogedot.kmdb.exceptions.RelationExistsException;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PreRemove;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;


@Entity
public class Genre extends KmdbEntity {

    @Column(unique = true)
    @NotEmpty
    @Getter @Setter
    private String name;

    // relations

    @ManyToMany(mappedBy = "genres")
    @Getter
    private Set<Movie> movies = new HashSet<>();

    @PreRemove
    private void preRemove() {
        if (!movies.isEmpty()) {
            throw new RelationExistsException(
                "Cannot delete genre '" + name + "'' because it has " + movies.size() + "associated movies");
        }
    }
}
