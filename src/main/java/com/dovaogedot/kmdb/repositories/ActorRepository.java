package com.dovaogedot.kmdb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.data.Actor;

@Repository
public interface ActorRepository extends JpaRepository<Actor, Long> {}
