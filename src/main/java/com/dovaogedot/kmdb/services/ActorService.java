package com.dovaogedot.kmdb.services;

import java.util.List;

import com.dovaogedot.kmdb.model.Actor;


public interface ActorService extends BaseService<Actor, Long> {
    List<Actor> findAllByName(String name);
}
