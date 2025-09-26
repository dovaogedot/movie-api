package com.dovaogedot.kmdb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.data.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {}
