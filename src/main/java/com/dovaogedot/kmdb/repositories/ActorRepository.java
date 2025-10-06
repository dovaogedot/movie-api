package com.dovaogedot.kmdb.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.dovaogedot.kmdb.model.Actor;


/**
 * CRUD repository for {@link Actor} entity
 */
@Repository
public interface ActorRepository extends BaseRepository<Actor, Long> {

    /**
     * Finds actor with given name
     * 
     * @param name actor's name
     * @return maybe actor
     */
    public Optional<Actor> findByName(String name);

    /**
     * Finds actors with given name
     * 
     * @param name actor's name
     * @return list of actors
     */
    public List<Actor> findAllByName(String name);

}
