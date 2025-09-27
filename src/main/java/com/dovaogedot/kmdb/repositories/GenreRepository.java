package com.dovaogedot.kmdb.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.model.Genre;

@Repository
public interface GenreRepository extends KmdbRepository<Genre> {
    @Query("SELECT g FROM Genre g WHERE g.name = :name")
    public Optional<Genre> findByName(String name);
}
