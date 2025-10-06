package com.dovaogedot.kmdb.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.NaturalId;

import com.dovaogedot.kmdb.dto.groups.Post;
import com.dovaogedot.kmdb.exceptions.RelationExistsException;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PreRemove;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter @Setter
@NoArgsConstructor
public class Genre extends BaseEntity<Long> {

    @Column(unique = true)
    @NaturalId
    @NotNull(groups = Post.class)
    @NotBlank
    private String name;

    // relations

    @JsonIgnore
    @ManyToMany(mappedBy = "genres")
    private Set<Movie> movies = new HashSet<>();

    //

    public Genre(String name) {
        this.name = name;
    }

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
