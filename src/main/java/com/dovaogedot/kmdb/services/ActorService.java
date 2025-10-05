package com.dovaogedot.kmdb.services;

import java.util.List;

import com.dovaogedot.kmdb.dto.ActorDTO;
import com.dovaogedot.kmdb.model.Actor;


public interface ActorService extends BaseService<Actor, Long, ActorDTO> {
    List<Actor> findAllByName(String name);
}
