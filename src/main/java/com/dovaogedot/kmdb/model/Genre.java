package com.dovaogedot.kmdb.model;

import java.util.HashMap;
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
@Getter @Setter
public class Genre extends BaseEntity<Long> {

    @Column(unique = true)
    @NotEmpty
    private String name;

    // relations

    @ManyToMany(mappedBy = "genres")
    private Set<Movie> movies = new HashSet<>();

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
