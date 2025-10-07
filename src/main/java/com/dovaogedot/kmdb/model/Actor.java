package com.dovaogedot.kmdb.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import com.dovaogedot.kmdb.dto.groups.Post;
import com.dovaogedot.kmdb.exceptions.RelationExistsException;
import com.dovaogedot.kmdb.utils.ISO8601LocalDateDeserializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PreRemove;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Actor extends BaseEntity<Long> {

    @NotNull(groups = Post.class)
    @NotBlank
    private String name;

    @NotNull(groups = Post.class)
    @JsonDeserialize(using = ISO8601LocalDateDeserializer.class)
    private LocalDate birthDate;

    // relations

    @JsonIgnore
    @ManyToMany(mappedBy = "actors")
    private final Set<Movie> movies = new HashSet<>();

    //

    public Actor(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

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
