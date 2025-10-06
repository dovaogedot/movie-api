package com.dovaogedot.kmdb.services.base;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.dovaogedot.kmdb.model.Actor;


public interface ActorService extends BaseService<Actor, Long> {
    Page<Actor> findByName(String name, Pageable page);
}
