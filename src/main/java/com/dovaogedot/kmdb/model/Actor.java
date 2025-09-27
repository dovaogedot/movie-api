package com.dovaogedot.kmdb.model;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private long id;

    // fields

    @NotEmpty
    @Getter
    @Setter
    private String name;

    @NotNull
    @Getter
    @Setter
    private Date birthDate;

    // relations

    @ManyToMany(mappedBy = "actors")
    @Getter
    private Set<Movie> movies = new HashSet<>();
}
