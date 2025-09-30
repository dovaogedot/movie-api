package com.dovaogedot.kmdb.model;

import java.time.LocalDate;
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
public class Actor extends KmdbEntity {

    @NotEmpty
    @Getter @Setter
    private String name;

    @NotNull
    @Getter @Setter
    private LocalDate birthDate;

    // relations

    @ManyToMany(mappedBy = "actors")
    @Getter
    private Set<Movie> movies = new HashSet<>();

    @PreRemove
    private void preRemove() {
        if (!movies.isEmpty()) {
            throw new RelationExistsException(
                "Cannot delete actor '" + name + "'' because it has " + movies.size() + "associated movies");
        }
    }
}
