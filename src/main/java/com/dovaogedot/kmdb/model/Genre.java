package com.dovaogedot.kmdb.model;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Genre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private long id;

    // fields

    @Column(unique = true)
    @NotEmpty
    @Getter
    @Setter
    private String name;

    // relations

    @ManyToMany(mappedBy = "genres")
    @Getter
    private Set<Movie> movies = new HashSet<>();
}
